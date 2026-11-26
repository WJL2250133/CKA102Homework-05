package hw6;


public class Calculator {
    int x;
	int y;
	public Calculator(){
	}
	public void powerXY(int x , int y) throws CalException{
		this.x = x;
		this.y = y;
		if ( this.x > 0 && this.y > 0) {
			System.out.println(x + " 的 " + y + " 次方是 " + Math.pow(x , y));
		}else if(this.x == 0 || (this.x == 0 && this.y == 0)){
			throw new CalException("底數為0沒有意義");
		}else if(this.y < 0) {
			throw new CalException("次方為負值結果不為整數");
		}
	}
}
