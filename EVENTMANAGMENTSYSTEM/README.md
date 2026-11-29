# Event Management System

## Run backend
1. Make sure MySQL is running and database credentials in `backend/eventmanagmentsystem/src/main/resources/application.properties` are correct.
2. Open a terminal in `backend/eventmanagmentsystem`.
3. Run `..\..\scripts\run-backend.bat` from Windows, or `mvnw.cmd spring-boot:run` after configuring JAVA_HOME.
4. Backend API: `http://localhost:8081/api`

## Run frontend
Open the `frontend` folder with VS Code Live Server. Live Server may use 5500, 5501, 5502, etc. The backend CORS configuration accepts localhost/127.0.0.1 on any port.

## If Events shows `Failed to fetch`
- Confirm the backend terminal shows Spring Boot started successfully.
- Open `http://localhost:8081/api/events` in Chrome. It should return JSON (possibly `[]`).
- Then refresh the frontend.

## Create events
Open `frontend/manage-events.html`, log in as the admin account, select category/venue/organizer, fill the required fields, and click **Create Event**.
