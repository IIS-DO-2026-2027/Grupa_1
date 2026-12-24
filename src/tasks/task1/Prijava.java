package tasks.task1;

public class Prijava {
	private Dnevnik dnevnik = new Dnevnik();

	public void prijaviKorisnika(String korisnickoIme) {
		dnevnik.zapisi("Korisnik " + korisnickoIme + " se prijavio.");
	}

}
