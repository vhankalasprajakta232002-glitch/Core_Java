
class Shape {
	double area;

	Shape() {
		this.area = 0.0;
	}

	Shape(double area) {

		this.area = area;
	}

	double getArea() {
		return area;
	}

	void setArea(double area) {
		this.area = area;
	}

}

class Circle extends Shape {
	double radius;

	Circle() {
		this.radius = 0.0;
  
	}

	Circle(double radius) {
		
		this.radius = radius;
		this.area = 3.14 * radius * radius;
	}

	double getRadius() {
		return radius;
	}

	void setRadius(double radius) {
		this.radius = radius;
		this.area=3.14 *radius * radius;
	}

	void displayAreaOfCircle() {
		System.out.println("area of circle is:" + area);
	}

}

class Triangle extends Shape {
	double length, breadth;

	Triangle() {
		this.length = 0.0;
		this.breadth = 0.0;
	}

	Triangle(double length, double breadth) {
		
		this.length = length;
		this.breadth = breadth;
		this.area = 0.5 * length * breadth;
	}

	double getLength() {
		return length;
	}

	void setLength(double length) {
		this.length = length;
		this.area=0.5 * this.length * this.breadth;
	}

	double getBreadth() {
		return breadth;
	}

	void setBreadth(double breadth) {
		this.breadth = breadth;
		
		this.area = 0.5 * this.length * this.breadth;
	}

	void displayAreaOfTriangle() {
		System.out.println("area of triangle is:" + area);
	}

}

class Rectangle extends Shape {
	double length;
	double breadth;

	Rectangle() {
	
		this.length = 0.0;
		this.breadth = 0.0;
	}

	Rectangle(double length, double breadth) {
	
		this.length = length;
		this.breadth = breadth;
		this.area = length * breadth;
	}

	double getLength() {
		return length;
	}

	void setLength(double length) {
		this.length = length;
		this.area = this.length * this.breadth;
	}

	double getBreadth() {
		return breadth;
	}

	void setBreadth(double breadth) {
		this.breadth = breadth;
		this.area = this.length * this.breadth;
	}

	void displayAreaOfRect() {
		System.out.println("area of rectangle:" + area);
	}

}

public class ShapeTest {

	public static void main(String[] args) {

		Circle c1 = new Circle(); // default
		c1.setRadius(2);
		c1.displayAreaOfCircle();
		
		System.out.println();
		Circle c2 = new Circle(5); // parameterized

		Triangle t1 = new Triangle();
		Triangle t2 = new Triangle(4, 6);

		Rectangle r1 = new Rectangle();
		Rectangle r2 = new Rectangle(5, 3);

	
		c2.displayAreaOfCircle();
		
		System.out.println();
		
		t1.displayAreaOfTriangle();
		t2.displayAreaOfTriangle();
		
		System.out.println();
		
	
		r1.displayAreaOfRect();
		r2.displayAreaOfRect();

	}

}
