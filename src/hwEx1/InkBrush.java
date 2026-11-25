package hwEx1;

public class InkBrush extends Pen{
	public InkBrush(String brand, int price) {
		super.setPrice(price);
		super.setBrand(brand);
	}
	public void write() {
		System.out.println("沾墨水再寫");
	}
	public double getPrice() {
		return super.price = price * 0.9;
	}
}
