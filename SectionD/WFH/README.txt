TRAINING INSTITUTE MANAGEMENT SYSTEM

Files:
- src/traininginstitute/DBConnection.java
- src/traininginstitute/Student.java
- src/traininginstitute/Course.java
- src/traininginstitute/StudentDAO.java
- src/traininginstitute/CourseDAO.java
- src/traininginstitute/EnrollmentDAO.java
- src/traininginstitute/TrainingInstituteService.java
- src/traininginstitute/Main.java
- database.sql

SETUP
1. Run database.sql in MySQL Workbench.
2. Open DBConnection.java.
3. Set USER and PASSWORD to your local MySQL credentials.
4. Add MySQL Connector/J to the project's classpath / referenced libraries.
5. Run traininginstitute.Main.

All Java files use package: traininginstitute

Note:
- Student deletion is blocked by the foreign key when enrollments exist.
- Enrollment insertion uses commit and rollback.
- The project uses ArrayList<Student> and HashMap<Integer, Course>.
