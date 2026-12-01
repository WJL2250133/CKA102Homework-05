package hw9;

public class Account {
	public int savings = 0;
	synchronized public void withDraw(int withDraw) {
		if (savings == 0) {
			System.out.println("熊大看到帳戶沒錢，暫停提款");
			try {
				wait();
			}catch(InterruptedException e) {
				
			}
			notify();
		}
		if (savings <= 2000) {
			System.out.println("熊大看見餘額在2000以下，要求匯款");
		}
		savings -= withDraw;
		System.out.println("熊大領了" + withDraw + "，帳戶共有: " + savings);
		
	}
	synchronized public void deposit(int deposit) {
		while(savings > 3000) {
			System.out.println("媽媽看到餘額在3000以上，暫停匯款");
			notify();
			System.out.println("熊大被媽媽告知帳戶已經有錢!");
			try {
				wait();
			}catch(InterruptedException e) {
				
			}
		}
		savings += deposit;
		System.out.println("媽媽存了" + deposit + "，帳戶共有: " + savings);
	}
	public static void main(String[] args) {
		Account account = new Account();
		BigBear bigbear = new BigBear(account);
		Mom mom = new Mom(account);
		bigbear.start();
		mom.start();
	}
}