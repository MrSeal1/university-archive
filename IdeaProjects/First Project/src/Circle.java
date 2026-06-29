public class Circle {
    public double radius;

    Circle(){}
    Circle(double radius) {
        this.radius = radius;
    }

    double perimiter() {
        return (2*this.radius*3.14);
    }

    double area() {
        return (radius*radius*3.14);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
