package tasks.task1;

public class Dnevnik {
	private int brojZapisa = 0;

	public Dnevnik() {
		System.out.println("Otvaranje datoteke dnevnik.txt ...");
	}

	public void zapisi(String poruka) {
		brojZapisa++;
		System.out.println("[" + brojZapisa + "] " + poruka);
	}

}
