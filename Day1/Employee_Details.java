class Employee {
    String name;
    double baseSalary;
    void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
    }
}
class Developer extends Employee {
    String programmingLanguage;
    void writeCode() {
        System.out.println(name + " is writing code in " + programmingLanguage);
    }
}
class Tester extends Employee {
    String testingTool;
    void runTests() {
        System.out.println(name + " is running tests with " + testingTool);
    }
}
class Employee_Details {
    public static void main(String[] args) {
        Developer dev = new Developer();
        dev.name = "Alice";
        dev.baseSalary = 80000;
        dev.programmingLanguage = "Java";
        dev.displayBasicInfo();
        dev.writeCode();

        Tester tester = new Tester();
        tester.name = "Bob";
        tester.baseSalary = 70000;
        tester.testingTool = "Selenium";
        tester.displayBasicInfo();
        tester.runTests();
    }
}