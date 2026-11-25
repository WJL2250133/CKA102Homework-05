package hw5;

public class MyRectangleMain {
	public static void main(String[] args) {
		MyRectangle mr1 = new MyRectangle();
		mr1.setDepth(10.0);
		mr1.setWidth(20.0);
		System.out.println(mr1.getArea());		
		MyRectangle mr2 = new MyRectangle(10.0, 20.0);
		System.out.println();
		System.out.println(mr2.getArea());
	}
}
