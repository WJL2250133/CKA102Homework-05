package hw5;

public class question5 {
	public static void main(String[] args) {
		System.out.println("驗證碼為:");
		genAuthCode();
	}
	public static void genAuthCode() {
		String[] A1 = {"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
		String[] a1 = {"a","b","c","d","e","f","g","h","i","j","k","l","m","n","o","p","q","r","s","t","u","v","w","x","y","z"};
		String[] n1 = {"1" ,"2" ,"3","4","5","6","7","8","9","0"};
		String[] code = new String[8];
		int countA1 = 0;
		int counta1 = 0;
		int countn1 = 0;
		int record = 0;
		while(true) {
			for (int i = 0 ; i < code.length; i++) {
				record = (int) ((Math.random() * 3 - 1 + 1) + 1);
				if(record == 1) {
					code[i] = A1[(int)(Math.random() * 25 - 0 + 1) + 0];
					countA1 += 1;
				}else if (record == 2) {
					code[i] = a1[(int)(Math.random() * 25 - 0 + 1) + 0];
					counta1 += 1;
				}else if (record == 3) {
					code[i] = n1[(int)(Math.random() * 9 - 0 + 1) + 0];
					countn1 += 1;
				}
			}
			if (countA1 + counta1 + countn1 == 8 && countA1 != 0 && counta1 != 0 && countn1 != 0) {
				break;
			}else if (countA1 == 0 || counta1 == 0 || countn1 == 0){
				for (int i = 0 ; i < code.length; i++) {
					code[i] = "";
				}
			}
		}
		for (int i = 0 ; i < code.length; i++) {
			System.out.print(code[i]);
		}
	}
}
