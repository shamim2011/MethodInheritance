package MethodInheritance_Overridden;

public class Circle extends Shape {
	double radious=5.5;
	double calculateArea() {
		return Math.PI*radious*radious;
	}
	double calculatePerimeter() {
		return 2*Math.PI*radious;
	}
}
