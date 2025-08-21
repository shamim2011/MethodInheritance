package MethodInheritance_Overridden;

public class ShapeApp {

	public static void main(String[] args) {
		Circle cr=new Circle();
		// Calling Inherited Method
		cr.draw();
		// Calling Overridden Method
		System.out.println(cr.calculateArea());
		// Calling Specific Method
		System.out.println(cr.calculatePerimeter());
		

	}

}
