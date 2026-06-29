
public class CompileTimePolymorphism {
    public static void main(String[] args) {
        CompileTimePolymorphism obj = new CompileTimePolymorphism();

        System.out.println("Area of square: " + obj.area(5));
        System.out.println("Area of rectangle: " + obj.area(5, 10));
        System.out.println("Area of circle: " + obj.area(7.5));
    }

    int area(int side) {
        return side * side; 
    }

    int area(int length, int width) {
        return length * width; 
    }

    double area(double radius) {
        return Math.PI * radius * radius; 
    }
}


