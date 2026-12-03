class Inputcleaner{
    String username;
}
class Task_11{
    public static void main(String [] args){
        Inputcleaner ic = new Inputcleaner();
        ic.username = " Java Developer ";
        System.out.println("Original: [" + ic.username + "]");
        System.out.println("After Trim: [" + ic.username.trim() + "]");
        System.out.println(ic);
    }
}