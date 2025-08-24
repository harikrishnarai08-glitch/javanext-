abstract class Shape {
   private double di;// di = dimension


   public Shape(double di) throws IllegalArgumentException {
    setDi  (di);
   }

   public double getDi() {
      return di;
   }

   private void setDi(double di) throws IllegalArgumentException {
      if (di <= 0) {
         throw new IllegalArgumentException("dimension must be positive.");
      }
      this.di = di;
   }

   public abstract void draw();
}

class Circle extends Shape {
   public Circle(double radius) throws IllegalArgumentException {
      super(radius);
   }

   @Override
   public void draw() {
      System.out.println("Draw Circle with radius " + getDi());
   }
}

class Square extends Shape {
   public Square(double side) throws IllegalArgumentException {
      super(side);
   }

   @Override
   public void draw() {
      System.out.println("Draw Square with side " + getDi());
   }
}

class Triangle extends Shape {
   public Triangle(double side) throws IllegalArgumentException {
      super(side);
   }

   @Override
   public void draw() {
      System.out.println("Draw Triangle with side " + getDi());
   }
}

public class ShapeDrawer {
   public static void main(String[] args) {
      Shape[] shapes = new Shape[3];
      try {
         shapes[0] = new Circle(5.0);
         shapes[1] = new Square(4.0);
         shapes[2] = new Triangle(3.0);

         for (Shape s : shapes) {
            s.draw();
         }
      } catch (IllegalArgumentException e) {
         System.out.println("Error: " + e.getMessage());
      }
   }
}