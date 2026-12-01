package hw9;

public class Contest implements Runnable {
	int counter = 0;
	String name;
	public Contest() {
		
	}
	public Contest(String name) {
		this.name = name;
	}
	public void run() {
		while(counter < 10) {
			try {
				Thread.sleep((int) (Math.random() * 3000 - 500 + 1) + 500);
			}catch(Exception e) {
				
			}
			counter++;
			System.out.println(name + "吃第" + counter + "碗飯");
		}
		if(counter == 10) {
			System.out.println(name + "吃完了!");
		}
	}
	public static void main(String[] args) {
		Contest c1 = new Contest("詹姆士");
		Thread t1 = new Thread(c1);
		Contest c2 = new Contest("饅頭人");
		Thread t2 = new Thread(c2);
		t1.start();
		t2.start();
		try {
			t1.join();
			t2.join();
		}catch (InterruptedException e) {
		}
		System.out.println("-----大胃王比賽結束-----");
	}
}
