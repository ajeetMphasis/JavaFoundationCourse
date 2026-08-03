package demo.util;

/*
 * Create a base class Shape with a method calculateArea(). Create subclasses Circle, Rectangle, and Triangle that override the calculateArea() method to calculate and return the area of the respective shapes. 

   Circle area = pi*r*r 

   Rectangle area = width * length 

   Triangle area = 0.5 * Base * Height 
 */

class Shape{
	double calculateArea() {
		return 0;
	}
}

class Circle extends Shape{
	double radius;
	Circle(double radius){
		this.radius=radius;
	}
	@Override
	double calculateArea() {
		return 3.14*radius*radius;
	}
}

class Rectangle extends Shape{
	double length,breadth;
	Rectangle(double length,double breadth){
		this.length=length;
		this.breadth=length;
	}
	@Override
	double calculateArea() {
		return length*breadth;
	}
}

class Triangle extends Shape{
	double Base,Height;
	Triangle(double Base, double Height){
		this.Base=Base;
		this.Height=Height;
	}
	@Override
	double calculateArea() {
		return 0.5*Base*Height;
	}
}

public class Problem14 {

	public static void main(String[] args) {
		Shape Cir= new Circle(4);
		Shape Rec= new Rectangle(5,4);
		Shape Tri= new Triangle(3,6);
		
		System.out.println("Area of Circle is: "+Cir.calculateArea());
		System.out.println("Area of Rectangle is: "+Rec.calculateArea());
		System.out.println("Area of Triangle is: "+Tri.calculateArea());
	

	}

}
