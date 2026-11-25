package hw5;

public class question2 {
	public static void randAvg() {
		int[] rand = new int[10];
		int sum = 0;
		int max = 0;
		for(int i = 0 ; i < rand.length; i++) {
			rand[i] = (int) (Math.random() * (100 - 0 + 1) + 0);
			System.out.print(rand[i] + " ");
			sum += rand[i];
			if (rand[i] >= max) {
				max = rand[i];
			}
		}
		System.out.println();
		System.out.println("max is " + max + " avg is " + sum / 10);
	}
	public static void main(String[] args) {
		randAvg();
	}
}
