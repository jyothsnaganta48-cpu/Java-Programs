
interface Drawable {
    void draw(); 
}

class Rectangle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a rectangle.");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Drawable shape = new Rectangle();
        shape.draw();
    }
}


