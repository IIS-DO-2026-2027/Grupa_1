package abstractFactory;

public class TestAbstractFactory {

	public static void main(String[] args) {
		BillFactory workBillFactory = new WorkBillFactory();
		BillManager manager = new BillManager(workBillFactory);
		
		manager.processBill("Tax");

	}

}
