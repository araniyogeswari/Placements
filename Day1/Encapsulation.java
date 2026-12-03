/*class car{
    private int speed=300;
    public void getter(){
        System.out.println(speed);
    }
    public void setter(int s){
        speed=s;
    }
}
class Encapsulation{
    public static void main(String[] args) {
        car c=new car();
        c.getter();
        c.setter(400);
        c.getter();
    }
}
class BankAccount {
    private String accountholder;
    private double balance;

    public void getter(String accountholder) {
        System.out.println("Account Holder: " + accountholder);
    }

    public void setter(String accountholder) {
        this.accountholder = accountholder;
    }

    public void getter(double balance) {
        System.out.println("Balance: " + this.balance);
    }

    public void setter(double balance) {
        if (balance < 0) {
            System.out.println("Invalid balance");
            return;
        }
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Invalid balance");
            return;
        }
        balance += amount;
    }

    public void deposite(double amount) {
        deposit(amount);
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Invalid balance");
            return;
        }
        if (amount > balance) {
            System.out.println("Invalid balance");
            return;
        }
        balance -= amount;
    }
}

class Encapsulation {
    public static void main(String[] args) {
        BankAccount b = new BankAccount();
        b.getter("John");
        b.setter("Yogi");
        b.setter(100);
        b.deposite(-25);
        b.getter(0);

        b.setter(-10);
        b.getter(0);
    }
}
*/
class Rectangle{
    private double length;
    private double width;

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Invalid dimensions");
            return;
        }
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Invalid dimensions");
            return;
        }
        this.width = width;
    }

    public void setDimensions(double length, double width) {
        if (length < 0 || width < 0) {
            System.out.println("Invalid dimensions");
            return;
        }
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

class Encapsulation {
    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.setDimensions(5, 3);
        System.out.println("Area: " + r.calculateArea());
        System.out.println("Perimeter: " + r.calculatePerimeter());
    }
}