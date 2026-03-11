package Even_Sem.ShoppingApplication;

public class Order {
	private int orderId;
	private String customerName;
	private String product;
	private int quantity;
	public Order(int orderId, String customerName, String product, int quantity) {
		super();
		this.orderId = orderId;
		this.customerName = customerName;
		this.product = product;
		this.quantity = quantity;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void display() {
        System.out.println("ID: " + orderId);
        System.out.println("Name: " + customerName);
        System.out.println("Course: " + product);
        System.out.println("Year: " + quantity);
    }	
	
	
	

}
