package traininginstitute;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

public class TrainingInstituteService {
    private final StudentDAO studentDAO = new StudentDAO();
    private final CourseDAO courseDAO = new CourseDAO();
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    private ArrayList<Student> students = new ArrayList<>();
    private HashMap<Integer, Course> courses = new HashMap<>();

    public void loadStudents() throws SQLException {
        students = studentDAO.getAllStudents();
        System.out.println("\nAll Students:");
        for (Student s : students) {
            s.display();
        }
    }

    public void loadCourses() throws SQLException {
        courses = courseDAO.getAllCourses();
        System.out.println("\nAll Courses:");
        for (Course c : courses.values()) {
            c.display();
        }
    }

    public void addStudent(Student s) throws SQLException {
        studentDAO.addStudent(s);
    }

    public void addCourse(Course c) throws SQLException {
        courseDAO.addCourse(c);
    }

    public void searchStudent(int id) throws SQLException {
        Student s = studentDAO.searchStudent(id);
        if (s != null) {
            s.display();
        } else {
            System.out.println("Student Not Found");
        }
    }

    public void updateStudent(Student s) throws SQLException {
        studentDAO.updateStudent(s);
    }

    public void deleteStudent(int id) throws SQLException {
        studentDAO.deleteStudent(id);
    }

    public void enrollStudent(int studentId, int courseId,
                              double amount) throws SQLException {
        enrollmentDAO.enrollStudent(studentId, courseId, amount);
    }

    public void displayCourses() throws SQLException {
        courseDAO.displayCourses();
    }

    public void displayEnrollments() throws SQLException {
        enrollmentDAO.displayEnrollments();
    }

    public void displayPendingFees() throws SQLException {
        enrollmentDAO.displayPendingFees();
    }

    public void displayCollection() throws SQLException {
        enrollmentDAO.displayCourseCollection();
    }
}
