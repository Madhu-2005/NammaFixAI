NAMMAFIX AI - FRONTEND + MYSQL STARTER

FRONTEND
1. Extract this ZIP.
2. Open the NammaFixAI_Frontend_SQL folder in VS Code.
3. Install the "Live Server" extension.
4. Open index.html, right-click, choose "Open with Live Server".
5. Use the links on the website to open Login, Register, Complaint and dashboard pages.

PAGES
- index.html: public landing page
- login.html: login UI preview
- register.html: registration UI preview
- complaint.html: complaint form preview
- citizen-dashboard.html: citizen complaint list (browser localStorage demo)
- officer-dashboard.html: officer table preview
- admin-dashboard.html: admin analytics preview

IMPORTANT
This is frontend-only preview. Register/login are NOT secure authentication.
The complaint form saves sample data in the current browser's localStorage only.
It does not send data to MySQL or a server yet. Do not use real personal data.
Spring Boot backend + API integration is the next phase.

MYSQL
1. Open MySQL Workbench.
2. Open database/nammafix_db.sql.
3. Execute the complete script.
4. Run SHOW TABLES; to verify the tables.

The SQL creates:
users, departments, officers, complaints, complaint_assignments,
complaint_images, complaint_status_history, ai_analysis, complaint_feedback.

For production, passwords must be securely hashed in the backend (e.g. BCrypt).
Never store plain-text passwords in the database.
