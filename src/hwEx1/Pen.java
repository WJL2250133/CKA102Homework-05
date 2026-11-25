package hwEx1;

public abstract class Pen {
	protected String brand;
	protected double price;
	public Pen() {
		
	}
	public Pen(int price , String brand) {
		this.price = price;
		this.brand = brand;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getPrice() {
		return price;
	}
	public String getBrand() {
		return brand;
	}
	public abstract void write();
}
