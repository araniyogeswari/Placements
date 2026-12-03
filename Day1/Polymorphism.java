//Compile Time Polymorphism: Method Overloading
/*
class Calculator {
    int add(int a, int b) {
        System.out.println(a + b);
        return a + b;
    }

    double add(double a, double b) {
        System.out.println(a + b);  
        return a + b;
    }

        int add(int a, int b, int c) {
            System.out.println(a + b + c);
            return a + b + c;
    }
}
class Polymorphism {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.add(5, 10);
     calc.add(5.5, 10.5);
       calc.add(5, 10, 15);
    }
}*/
//run timr Polymorphism: Method Overridingc
class Calculator {
    int add(int a, int b) {
        System.out.println(a + b);
        return a + b;
    }
}
class AdvancedCalculator extends Calculator {
    @Override
    int add(int a, int b) {
        System.out.println("Advanced addition: " + (a + b));
        return a + b;
    }
}
class Polymorphism {
    public static void main(String[] args) {
        Calculator calc = new AdvancedCalculator();
        calc.add(5, 10);
    }
}