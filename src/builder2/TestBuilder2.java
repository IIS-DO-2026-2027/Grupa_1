package builder2;

public class TestBuilder2 {

	public static void main(String[] args) {
		Sandwich.Builder builder = new Sandwich.Builder("Lepinja");
		
		builder.spread("urnebes").spread("pavlaka").meat("šunka").salad("zelena").spread("majonez");
		builder.meat("kulen");
		
		Sandwich sandwich = builder.build();
		builder.meat("pečenica");
		
		System.out.println(sandwich);
	}

}
