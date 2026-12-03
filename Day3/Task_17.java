class MessageBuilder {
    String firstName;
    String lastName;
}
public class Task_17 {
    public static void main(String[] args) {
        MessageBuilder mb = new MessageBuilder();
        mb.firstName = "Java";
        mb.lastName = "Developer";
        String fullName = mb.firstName.concat(" ").concat(mb.lastName);
        System.out.println("Welcome, " + fullName);
    }
}