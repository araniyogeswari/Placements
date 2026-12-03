/*class parent{
    void name(){
        System.out.println("This is parent class");
    }
}
class child extends parent{
   
}
class Inheritance{
    public static void main(String[] args) {
        child c=new child();
        c.name();
    }
}
//Single Inheritance
class vehicle{
    void name(){
        System.out.println("This is parent class");
    }
    public void displayDetails(){
       String brand="Ford";
        String modelname="Mustang";
        System.out.println("Brand: " + brand);
        System.out.println("Model Name: " + modelname);
    }
    public void honk(){
    System.out.println("Tuut, tuut!");
   }

}
class car extends vehicle{
   
}
class Inheritance{
    public static void main(String[] args) {
        car c=new car();
        c.name();
        c.honk();
        c.displayDetails();
    }
}
//HIERARCHICAL INHERITANCE
class shape{
     String color = "Blue";

    void area(){
        System.out.println("This is parent class");
    }

    public void displayColor(){
        System.out.println("Color: " + color);
    }
}
class rectangle extends shape{
    void area(int length,int breadth){
        System.out.println("Area of rectangle: "+(length*breadth));
    }
}
class circle extends shape{
    void area(int radius){
        System.out.println("Area of circle: "+(3.14*radius*radius));
    }
}
class Inheritance{
    public static void main(String[] args) {
        rectangle r=new rectangle();
        r.area(5,10);
        r.displayColor();
        circle c=new circle();
        c.area(7);
        c.displayColor();
    }
}
//MULTILEVEL INHERITANCE
class Person {
    String name;

    void displayPerson() {
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    int empId;

    void displayEmployee() {
        System.out.println("Employee ID: " + empId);
    }
}

class Manager extends Employee {
    String department;

    void displayManager() {
        System.out.println("Department: " + department);
    }
}
class Inheritance{
    public static void main(String[] args) {
        Manager m=new Manager();
        m.name="John";
        m.empId=12345;
        m.department="Sales";
        m.displayPerson();
        m.displayEmployee();
        m.displayManager();
    }
}*/
//HYBRID INHERITANCE
class Device{
String powersource;
void turnOn(){
    System.out.println("Device powered on");
}    
}
class Mobile extends Device{
  double screenSize;
    void makeCall(){
        System.out.println("Making a call");
    }
}
class Android extends Mobile{
    void openplaystore(){
        System.out.println("Opening Play Store");
    }
}
class iphone extends Mobile{
    void openappstore(){
        System.out.println("Opening App Store");
    }
}
class Inheritance{
    public static void main(String[] args) {
        //child android
        Android a=new Android();
        a.turnOn();
        a.makeCall();
        a.openplaystore();
    
    //child iphone
        iphone i=new iphone();
        i.turnOn();
        i.makeCall();
        i.openappstore();
       
    }
}