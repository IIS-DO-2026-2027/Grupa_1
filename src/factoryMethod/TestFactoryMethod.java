package factoryMethod;

public class TestFactoryMethod {

	public static void main(String[] args) {
		ConcreteBillManager manager = new ConcreteBillManager();
		manager.calculateBill("Gas");

	}

}
