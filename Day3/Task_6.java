class EmailChecker {
    String email;

    public static void main(String[] args) {

        EmailChecker obj = new EmailChecker();

        // Initialize email
        obj.email = "student@gmail.com";

        // Check whether email contains @
        if (obj.email.contains("@")) {
            System.out.println("Email contains @");
        } else {
            System.out.println("Email does not contain @");
        }

        // Check whether email contains gmail
        if (obj.email.contains("gmail")) {
            System.out.println("Email contains gmail");
        } else {
            System.out.println("Email does not contain gmail");
        }
    }
}
