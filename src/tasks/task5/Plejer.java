package tasks.task5;

// Opis zadatka se nalazi u klasi TestPlejer
public class Plejer {
	private String stanje = "zaustavljen";

	public void pusti() {
		if (stanje.equals("zaustavljen")) {
			stanje = "pusta";
			System.out.println("Pesma se pušta.");
		} else if (stanje.equals("pusta")) {
			System.out.println("Pesma se već pušta.");
		} else if (stanje.equals("pauziran")) {
			stanje = "pusta";
			System.out.println("Nastavak puštanja pesme.");
		}
	}

	public void pauziraj() {
		if (stanje.equals("zaustavljen")) {
			System.out.println("Ne možete pauzirati. Plejer je zaustavljen.");
		} else if (stanje.equals("pusta")) {
			stanje = "pauziran";
			System.out.println("Pesma je pauzirana.");
		} else if (stanje.equals("pauziran")) {
			System.out.println("Pesma je već pauzirana.");
		}
	}

	public void zaustavi() {
		if (stanje.equals("zaustavljen")) {
			System.out.println("Plejer je već zaustavljen.");
		} else if (stanje.equals("pusta")) {
			stanje = "zaustavljen";
			System.out.println("Plejer je zaustavljen.");
		} else if (stanje.equals("pauziran")) {
			stanje = "zaustavljen";
			System.out.println("Plejer je zaustavljen.");
		}
	}

}
