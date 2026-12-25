class Shape {
    int length;
    int breadth;

    Shape(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void display() {
        System.out.println(length + " " + breadth);
    }
}

class Rectangle extends Shape {
    Rectangle(int length, int breadth) {
        super(length, breadth);
    }

    void area() {
        System.out.println(length * breadth);
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
        r.display();
        r.area();
    }
}
