package tasks.task1;

public class Korpa {
	private Dnevnik dnevnik = new Dnevnik();

	public void dodajProizvod(String proizvod) {
		dnevnik.zapisi("Proizvod " + proizvod + " je dodat u korpu.");
	}

}
