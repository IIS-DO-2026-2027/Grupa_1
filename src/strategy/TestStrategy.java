package strategy;

public class TestStrategy {

	public static void main(String[] args) {
		ShoppingCart studentShoppingCart = new ShoppingCart(new StudentDiscount());
		ShoppingCart pensionersShoppingCart = new ShoppingCart(new PensionersDiscount());
		
		double amount = 100;
		System.out.println("Cena za studente je: " + studentShoppingCart.calculateTotal(amount));
		System.out.println("Cena za penzionere je: " + pensionersShoppingCart.calculateTotal(amount));

		//ObjectOtuputStream - klasa u jeziku Java koja omogućava upis objekata u tok podataka (stream) - .bin
		//ObjectInputStream
		
		//BuffredWriter - klasa u jeziku Java koja omogućava upis podataka u tok podataka (stream) - .txt
		//BuffredReader ...readLine();                                                  
	}

}
