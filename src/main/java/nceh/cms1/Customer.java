package nceh.cms1;

public class Customer {
	private long cusId;
	private String cusName;
	private long cusContact;
	public Customer(long cusId, String cusName, long cusContact) {
		super();
		this.cusId = cusId;
		this.cusName = cusName;
		this.cusContact = cusContact;
	}
	@Override
	public String toString() {
		return "Customer [cusId=" + cusId + ", cusName=" + cusName + ", cusContact=" + cusContact + "]";
	}

}
