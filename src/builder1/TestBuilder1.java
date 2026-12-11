package builder1;

public class TestBuilder1 {

	public static void main(String[] args) {
		PizzaChef chef = new PizzaChef(new SeafoodPizzaBuilder());
		Pizza pizza = chef.makePizza();
		
		System.out.println(pizza);
	}

}
