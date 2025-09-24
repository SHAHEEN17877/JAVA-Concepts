package abstraction;

interface Shape {
    void draw();
    double area();
}

class Ex3 implements Shape {
    double radius = 5;

    public void draw() {
        System.out.println("Drawing Circle");
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Ex3 c = new Ex3();
        c.draw();
        System.out.println("Area: " + c.area());
    }
}
