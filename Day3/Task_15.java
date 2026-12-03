class FileValidator {
    String fileName;
}
public class Task_15 {
    public static void main(String[] args) {
        FileValidator fv = new FileValidator();
        fv.fileName = "student_report.pdf";
        if (fv.fileName.endsWith(".pdf")) {
            System.out.println("PDF File");
        }
        else {
            System.out.println("Different File Format");
        }
    }
}