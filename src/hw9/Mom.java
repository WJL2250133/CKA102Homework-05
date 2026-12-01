package hw9;

public class Mom extends Thread{
	Account account;
	public Mom() {
	}
	public Mom(Account account) {
		this.account = account;
	}
	public void run() {
		for (int i = 0; i <= 10; i++) {
			account.deposit(2000);
		}
	}
}
