package tasks.task4;

/*
 * ZADATAK 4
 * 
 * Primer: Meteorološka stanica meri temperaturu i vlažnost vazduha. Svaki put
 * kada se izmeri nova vrednost, mobilna aplikacija i TV prognoza treba da
 * prikažu nove podatke.
 * 
 * Problem: Klasa MeteoroloskaStanica direktno poziva metode konkretnih klasa
 * MobilnaAplikacija i TvPrognoza, i isti kod za obaveštavanje se ponavlja u
 * svakoj set metodi. Ako želimo da dodamo novi prikaz (npr. digitalni bilbord
 * na ulici) ili da tokom rada programa prestanemo da obaveštavamo TV prognozu,
 * moramo da menjamo klasu MeteoroloskaStanica.
 * 
 * Zadatak:
 *  a) Prepoznati koji obrazac je potrebno primeniti i realizovati ga
 *     (bez korišćenja ugrađenih klasa iz paketa java.util) tako da se na
 *     stanicu tokom rada programa može prijaviti i odjaviti proizvoljan broj
 *     prikaza, a da stanica sama obavesti sve prijavljene prikaze kada se
 *     promeni temperatura ili vlažnost.
 *  b) Izmeniti metodu main tako da se prijave oba prikaza, promene vrednosti,
 *     zatim odjavi TV prognoza i ponovo promeni temperatura.
 */
public class TestMeteoroloskaStanica {

	public static void main(String[] args) {
		MobilnaAplikacija aplikacija = new MobilnaAplikacija();
		TvPrognoza tvPrognoza = new TvPrognoza();

		MeteoroloskaStanica stanica = new MeteoroloskaStanica(aplikacija, tvPrognoza);

		stanica.setTemperatura(21.5);
		stanica.setVlaznost(60);
	}

}
