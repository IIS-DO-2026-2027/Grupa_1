package tasks.task1;

public class Placanje {
	private Dnevnik dnevnik = new Dnevnik();

	public void plati(double iznos) {
		dnevnik.zapisi("Plaćeno je " + iznos + " dinara.");
	}

}
