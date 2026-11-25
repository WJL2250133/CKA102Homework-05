package hwEx1;

public class Pencil extends Pen{

	public Pencil(String brand, int price) {
		super.setPrice(price);
		super.setBrand(brand);
	}
	public void write() {
		System.out.println("削鉛筆再寫");
		
	}
	public double getPrice() {
		return super.price *= 0.8;
	}
	

}
