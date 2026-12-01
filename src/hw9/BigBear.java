package hw9;

public class BigBear extends Thread{
	Account account;
	public BigBear() {
		
	}
	public BigBear(Account account) {
		this.account = account;
	}
	public void run(){
		for(int i = 1 ; i <= 10; i++) {
			account.withDraw(1000);
		}
	}
}
