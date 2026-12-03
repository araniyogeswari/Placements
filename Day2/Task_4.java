
class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Square extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a square");
    }
}

 class Task_4 {
    public static void main(String[] args) {

        Shape s;

        s = new Circle();
        s.draw();

        s = new Square();
        s.draw();
    }
}
