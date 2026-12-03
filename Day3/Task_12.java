class FormValidator {
    String name;
}

public class Task_12 {
    public static void main(String[] args) {

        FormValidator fv = new FormValidator();

        fv.name = "";

        if (fv.name.isEmpty()) {
            System.out.println("Name is required");
        } 
        else {
            System.out.println("Name submitted successfully");
        }
    }
}