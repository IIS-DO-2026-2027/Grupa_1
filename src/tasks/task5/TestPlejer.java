package tasks.task5;

/*
 * ZADATAK 5
 * 
 * Primer: Muzički plejer ima tri dugmeta: pusti, pauziraj i zaustavi.
 * Ponašanje svakog dugmeta zavisi od toga u kom se stanju plejer trenutno
 * nalazi (zaustavljen, pušta pesmu, pauziran). Na primer, pauziranje ima
 * smisla samo dok se pesma pušta, a zaustavljen plejer ne može da se pauzira.
 * 
 * Problem: Klasa Plejer pamti stanje kao String i u svakoj metodi proverava
 * trenutno stanje kroz niz if-else grananja. Dodavanje novog stanja
 * (npr. "premotavanje") zahtevalo bi menjanje svake metode.
 * 
 * Zadatak:
 *  a) Prepoznati koji obrazac je potrebno primeniti i realizovati ga tako da
 *     svako stanje plejera bude predstavljeno posebnom klasom
 *     (ZaustavljenoStanje, PustanjeStanje, PauziranoStanje), a da sama
 *     stanja menjaju trenutno stanje plejera.
 *     Plejer i sva stanja treba da implementiraju interfejs PlejerPonasanje
 *     sa metodama pusti(), pauziraj() i zaustavi().
 *  b) Metoda main mora da radi i da daje isti ispis kao pre izmene.
 */
public class TestPlejer {

	public static void main(String[] args) {
		Plejer plejer = new Plejer();

		plejer.pauziraj();
		plejer.pusti();
		plejer.pusti();
		plejer.pauziraj();
		plejer.pusti();
		plejer.zaustavi();
		plejer.zaustavi();
	}

}
