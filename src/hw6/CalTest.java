package hw6;

import java.util.Scanner;

public class CalTest {
	public static void main(String[] args) {
		Calculator c = new Calculator();
		Scanner scan = new Scanner(System.in);
		System.out.println("enter x value");
		int x = scan.nextInt();
		System.out.println("enter y value");
		int y = scan.nextInt();
		try {
			c.powerXY(x, y);
		} catch (CalException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		scan.close();
	}
}
