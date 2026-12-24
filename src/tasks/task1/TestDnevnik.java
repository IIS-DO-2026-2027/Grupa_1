package tasks.task1;

/*
 * ZADATAK 1
 * 
 * Primer: Online prodavnica vodi dnevnik (log) događaja u aplikaciji.
 * Klasa Dnevnik predstavlja datoteku dnevnik.txt u koju se upisuju svi
 * događaji (prijava korisnika, dodavanje u korpu, plaćanje...). Svaki zapis
 * dobija redni broj.
 * 
 * Problem: U aplikaciji postoji samo jedna datoteka dnevnika, ali trenutno
 * svaka klasa (Prijava, Korpa, Placanje) pravi svoj objekat klase Dnevnik.
 * Zbog toga se datoteka otvara više puta, a redni brojevi zapisa kreću
 * ispočetka u svakoj klasi (pokrenuti main i pogledati ispis).
 * 
 * Zadatak:
 *  a) Prepoznati koji obrazac je potrebno primeniti i realizovati ga
 *     tako da u celom programu može da postoji samo jedan objekat klase
 *     Dnevnik. Objekat treba da se kreira tek onda kada je prvi put potreban.
 *  b) Izmeniti klase Prijava, Korpa i Placanje, kao i metodu main,
 *     tako da koriste taj jedan objekat.
 *  c) U metodi main proveriti (ispisom) da li je svuda u pitanju isti objekat.
 */
public class TestDnevnik {

	public static void main(String[] args) {
		Prijava prijava = new Prijava();
		Korpa korpa = new Korpa();
		Placanje placanje = new Placanje();

		prijava.prijaviKorisnika("pera123");
		korpa.dodajProizvod("Slušalice");
		korpa.dodajProizvod("Miš");
		placanje.plati(4500);

		Dnevnik dnevnik = new Dnevnik();
		dnevnik.zapisi("Aplikacija se gasi.");
	}

}
