abstract class Shape{
    protected int x, y;
    
    public Shape(int x, int y){
        this.x = x;
        this.y = y;
    }
    public abstract void erase();
    public abstract void draw();
    public void moveTo(int newX, int newY){
        erase();
        this.x = newX;
        this.y = newY;
        draw();
    }
}


class Circle extends Shape{
    // protected int r;
    public Circle(int x, int y){
        super(x, y);
        // this.r = r;
        draw(); // Tu dong ve hinh khi doi tuong duoc goi
    }

    public void erase(){
        System.out.println("Erase a circle at the center with coordinates: ");
        System.out.println("x = " + this.x + " | y: " + this.y);
    }

    public void draw(){
        System.out.println("Draw a circle at the center with coordinates: ");
        System.out.println("x = " + this.x + " | y = " + this.y);
        // System.out.println("And has a radius: " + this.r);
    }
}


class Square extends Shape{
    // protected int e;
    public Square(int x, int y){
        super(x, y);
        // this.e = e;
        draw();
    }
    public void draw(){
        System.out.println("Draw a square at center with coordinates: ");
        System.out.println("x = " + this.x + " | y = " + this.y);
        // System.out.println("And has a edge: " + this.e);
    }
    public void erase(){
        System.out.println("Erase a square at the center with coordinates: ");
        System.out.println("x = " + this.x + " | y: " + this.y);
    }
}


public class Main{
    public static void main(String[] args) {
        // No input
        System.out.println("BAN DAU: ");
        Circle c = new Circle(10, 10);
        System.out.println();
        System.out.println("SAU: ");
        c.moveTo(20, 20);
    }
}