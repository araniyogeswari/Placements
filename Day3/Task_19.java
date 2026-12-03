class StudentProcessor{
    String fullname;
}
class Task_19{
    public static void main (String [] args){
        StudentProcessor sp = new StudentProcessor();
        sp.fullname = "Arani Yogeswari";
        String cleanedName = sp.fullname.trim();
        System.out.println( cleanedName);
        String a = cleanedName.toUpperCase();
        System.out.println(a);
        System.out.println(a.length());
        int space = a.indexOf(" ");
        String firstName = a.substring(0, space);
        System.out.println("First Name: " + firstName);
        String lastName = a.substring(space + 1);
        System.out.println("Last Name: " + lastName);
        if (a.startsWith("Arani")) {
            System.out.println("Validation: Valid Name");
        }
        else {
            System.out.println("Validation: Invalid Name");
        }


    }
}
