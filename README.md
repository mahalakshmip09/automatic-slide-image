# Jaisrie Marketing — Customer Database Backend

This is a complete **Spring Boot + MySQL** backend that saves customer enquiries
from the "Send Us a Message" form on **jaisriemarketing.shop** into a database.

---

## 1. What this does

When someone fills out your contact form (Name, Mobile, Email, Service Required, Message)
and clicks "Send Message", their details get saved permanently into a MySQL database
table called `customers`, instead of just emailing you or disappearing.

You can then view all enquiries via the API, or build a simple admin page on top of it.

---

## 2. Project structure

```
jaisrie-backend/
├── pom.xml                         <- Maven dependencies (MySQL + PostgreSQL drivers)
├── Dockerfile                      <- Used by Render to build & run the app
├── render.yaml                     <- One-click Render Blueprint (web service + database)
├── database_setup.sql              <- Run this in MySQL (local development)
├── database_setup_postgres.sql     <- Run this in Postgres (optional, Render usually auto-creates)
├── frontend-integration.html       <- JS to connect your existing form
└── src/main/
    ├── java/com/jaisrie/marketing/
    │   ├── MarketingBackendApplication.java   <- main() entry point
    │   ├── model/Customer.java                <- database table definition
    │   ├── dto/CustomerRequest.java            <- incoming form data + validation
    │   ├── repository/CustomerRepository.java <- database queries
    │   ├── service/CustomerService.java        <- business logic
    │   ├── controller/CustomerController.java  <- API endpoints
    │   └── config/GlobalExceptionHandler.java  <- clean error messages
    └── resources/
        └── application.properties              <- DB connection settings (env-var driven)
```

---

## 3. Setup steps

### Step 1 — Install requirements
- Java 17+ → https://adoptium.net
- Maven → https://maven.apache.org/download.cgi
- MySQL 8 → https://dev.mysql.com/downloads/mysql/

### Step 2 — Create the database
Open MySQL Workbench, phpMyAdmin, or terminal, and run:
```bash
mysql -u root -p < database_setup.sql
```
This creates the `jaisrie_db` database and `customers` table.

### Step 3 — Set your password
Open `src/main/resources/application.properties` and replace:
```properties
spring.datasource.password=YOUR_MYSQL_PASSWORD
```
with your actual MySQL root password.

### Step 4 — Run the application
```bash
cd jaisrie-backend
mvn spring-boot:run
```
You should see:
```
Jaisrie Marketing backend started successfully
API ready at: http://localhost:8080/api/customers
```

### Step 5 — Test it
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Ravi Kumar",
    "mobileNumber": "9876543210",
    "email": "ravi@example.com",
    "serviceRequired": "Residential Solar",
    "message": "Interested in a 3kW rooftop system"
  }'
```

Expected response:
```json
{ "success": true, "message": "Thank you! We'll call you within 24 hours.", "id": 1 }
```

View all saved enquiries:
```bash
curl http://localhost:8080/api/customers
```

---

## 4. Deploying to Render.com (step-by-step)

Your website is static HTML hosted somewhere else (Hostinger, GitHub Pages, etc.).
The Spring Boot backend needs to run on a **separate server** — Render hosts that part.

> **Important — read before you start:**
> Render does **not** offer a free MySQL database. It only gives a free **PostgreSQL**
> database, and that free database **expires automatically** (Render has changed this
> window between 30 and 90 days across plan generations — check your dashboard for the
> exact expiry date shown when you create it). After it expires you must upgrade to a
> paid instance (~$6-7/month) or your data becomes inaccessible.
>
> This project already supports **both** MySQL and PostgreSQL — the driver and
> `application.properties` are pre-configured for either. For Render, follow the
> PostgreSQL steps below.

### Step 1 — Push this project to GitHub
Render deploys from a Git repository, not a zip upload.
```bash
cd jaisrie-backend
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/jaisrie-backend.git
git push -u origin main
```
(Create the empty repo on github.com first if you haven't.)

### Step 2 — Create a free PostgreSQL database on Render
1. Go to https://dashboard.render.com → **New +** → **Postgres**
2. Name it `jaisrie-db`, choose the **Free** plan and a region close to India (e.g. Singapore)
3. Click **Create Database** — wait ~1 minute for it to spin up
4. On the database page, note the **Internal Database URL**, **username**, and **password**
   shown under the "Connections" section (you'll wire these up automatically in Step 4)

### Step 3 — Create the web service for your Spring Boot app
1. Go to **New +** → **Web Service**
2. Connect your GitHub account and select the `jaisrie-backend` repo
3. Render will detect the `Dockerfile` in this project automatically — set:
   - **Runtime**: Docker
   - **Region**: same region you picked for the database
   - **Plan**: Free
4. Don't click Create yet — first add the environment variables in Step 4

### Step 4 — Connect the database to the web service
Still on the web service creation screen, scroll to **Environment Variables** and add:

| Key | Value |
|---|---|
| `DB_URL` | `jdbc:postgresql://<hostname-from-step-2>/jaisrie_db` |
| `DB_USERNAME` | the username shown on your database page |
| `DB_PASSWORD` | the password shown on your database page |

> Tip: Render lets you reference the database directly instead of copy-pasting —
> click **Add Environment Variable** → **Add from Database** → pick `jaisrie-db`.
> This auto-fills the connection string and stays in sync if it ever changes.

Click **Create Web Service**. Render will build your Docker image and deploy it —
this takes 3-5 minutes on first deploy. Watch the **Logs** tab; you're looking for:
```
Jaisrie Marketing backend started successfully
```

### Step 5 — Get your live URL
Once deployed, Render shows your URL at the top of the service page, e.g.:
```
https://jaisrie-backend.onrender.com
```
Test it:
```bash
curl https://jaisrie-backend.onrender.com/api/customers
```
You should get back `[]` (empty list) if no enquiries have been saved yet.

### Step 6 — Using render.yaml instead (optional shortcut)
This project includes a `render.yaml` file. If you'd rather skip Steps 2-4 entirely,
go to **New +** → **Blueprint**, point it at your GitHub repo, and Render reads
`render.yaml` to create the database **and** web service together, pre-wired.

### Step 7 — Connect your live website to the API
1. Open `frontend-integration.html` and change:
   ```js
   const API_URL = "http://localhost:8080/api/customers";
   ```
   to:
   ```js
   const API_URL = "https://jaisrie-backend.onrender.com/api/customers";
   ```
2. Paste that `<script>` block into your contact form page on jaisriemarketing.shop
3. Make sure your form's input names match: `name`, `mobile`, `email`, `service`, `message`

### Known limitation: free tier "cold starts"
Render's **free web services spin down after 15 minutes of no traffic**. The next
visitor who submits the form will wait ~30-60 seconds for the server to wake up
before they get a response. This is normal on the free tier — upgrading to the
$7/month Starter plan removes this delay entirely.

---

## 5. Security notes (read before going live)

- **Never commit your real database password to GitHub.** Use environment variables instead:
  ```properties
  spring.datasource.password=${DB_PASSWORD}
  ```
- The `@CrossOrigin` in `CustomerController.java` is already locked to only allow
  requests from `jaisriemarketing.shop` — this stops random websites from submitting to your API.
- Consider adding a simple CAPTCHA (e.g. Google reCAPTCHA) on the form to block spam bots.
- For production, change `spring.jpa.hibernate.ddl-auto=update` to `validate` so Hibernate
  never silently alters your live table structure.

---

## 6. Optional next steps

- Add an **admin login page** to view/search/export enquiries (Spring Security)
- Send a **WhatsApp/SMS notification** to your phone whenever a new enquiry comes in (Twilio API)
- Export enquiries to **Excel/CSV** for follow-up calls
- Add **pagination** to `/api/customers` if enquiries grow into the thousands
