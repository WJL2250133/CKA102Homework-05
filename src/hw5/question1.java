package hw5;

import java.util.Scanner;

public class question1 {
	public static void starSquare(int width, int height) {
		System.out.println("enter height and width");
		Scanner scan = new Scanner(System.in);
		int w = scan.nextInt();
		int h = scan.nextInt();
		for (int i = 0; i < h; i++) {
			for (int j = 0 ; j < w; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		scan.close();
	}
	public void main(String[] args) {
		starSquare(5 , 4);
	}

}
