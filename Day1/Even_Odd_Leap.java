import java.util.Scanner;
public class Even_Odd_Leap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        if ((year % 400 == 0) ||(year % 4 == 0 && year % 100 != 0))
        {
            System.out.println(year + " is a Leap Year");
        }
         else {

            System.out.println(year + " is not a Leap Year");
    }
        sc.close();

        }
            }
            
            

