class WebsiteValidator {
    String url;
}

public class Task_14{
    public static void main(String[] args) {

        WebsiteValidator wv = new WebsiteValidator();

        wv.url = "https://www.google.com";

        if (wv.url.startsWith("https://")) {
            System.out.println("Secure Website URL");
        }
        else {
            System.out.println("Invalid Website Protocol");
        }
    }
}