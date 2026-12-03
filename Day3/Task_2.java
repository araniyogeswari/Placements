class StudentName {

    String name;
}

public class Task_2 {

    public static void main(String[] args) {

        StudentName sn = new StudentName();

        sn.name = "Saran Velmurugan";

        System.out.println("Length: " + sn.name.length());

        System.out.println("First Character: " + sn.name.charAt(0));

        System.out.println("Fifth Character: " + sn.name.charAt(4));

        System.out.println("Last Character: " +
                sn.name.charAt(sn.name.length() - 1));
    }
}