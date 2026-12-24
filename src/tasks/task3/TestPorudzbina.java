package tasks.task3;

/*
 * ZADATAK 3
 * 
 * Primer: Online prodavnica računa ukupnu cenu porudžbine kao zbir vrednosti
 * robe i cene dostave. Cena dostave zavisi od izabranog načina dostave:
 *  - pošta:               250 dinara + 40 dinara po kilogramu
 *  - kurirska služba:     400 dinara + 60 dinara po kilogramu
 *  - lično preuzimanje:   besplatno
 * 
 * Problem: Svi načini obračuna dostave su u jednoj metodi klase
 * Porudzbina pomoću if-else grananja. Prodavnica uskoro uvodi nove načine
 * dostave (paketomat, dostava međugradskim prevozom...), a svaki novi način 
 * zahteva menjanje postojeće klase Porudzbina.
 * 
 * Zadatak:
 *  a) Prepoznati koji obrazac je potrebno primeniti i realizovati ga tako da
 *     svaki način obračuna dostave bude u posebnoj klasi (PostanskaDostava,
 *     KurirskaDostava, LicnoPreuzimanje), a da klasa Porudzbina dobije način
 *     dostave koji koristi i ne zna kako se on računa.
 *  b) Izmeniti metodu main tako da ispiše ukupnu cenu porudžbine od 3000
 *     dinara i težine 2.5 kg za sva tri načina dostave.
 */
public class TestPorudzbina {

	public static void main(String[] args) {
		Porudzbina porudzbina = new Porudzbina();

		double vrednost = 3000;
		double tezina = 2.5;

		System.out.println("Ukupno (pošta): " + porudzbina.izracunajUkupno("posta", vrednost, tezina));
		System.out.println("Ukupno (kurir): " + porudzbina.izracunajUkupno("kurir", vrednost, tezina));
		System.out.println("Ukupno (lično preuzimanje): " + porudzbina.izracunajUkupno("preuzimanje", vrednost, tezina));
	}

}
