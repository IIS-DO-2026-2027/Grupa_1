package tasks.task3;

// Opis zadatka se nalazi u klasi TestPorudzbina
public class Porudzbina {

	public double izracunajUkupno(String nacinDostave, double vrednost, double tezina) {
		double cenaDostave;

		if (nacinDostave.equals("posta"))
			cenaDostave = 250 + 40 * tezina;
		else if (nacinDostave.equals("kurir"))
			cenaDostave = 400 + 60 * tezina;
		else if (nacinDostave.equals("preuzimanje"))
			cenaDostave = 0;
		else
			cenaDostave = 0;

		return vrednost + cenaDostave;
	}

}
