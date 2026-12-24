package tasks.task2;

import java.awt.Color;

import mvc.Point;

/*
 * ZADATAK 2
 * 
 * Primer: Aplikacija za crtanje ima opciju "Dupliraj" kojom korisnik pravi
 * kopiju već nacrtanog kruga. Klasa Krug sadrži centar (objekat klase Point),
 * poluprečnik i boju.
 * 
 * Problem: Kod za pravljenje kopije kruga se ponavlja svaki put kada je
 * potrebna nova kopija (pogledati metodu main). Pored toga, kod treće kopije
 * je napravljena "skraćena" verzija koja deli isti objekat centra sa
 * originalom, pa pomeranje kopije pomera i originalni krug!
 * 
 * Zadatak:
 *  a) Prepoznati koji obrazac je potrebno primeniti i realizovati ga tako
 *     što će se u klasi Krug napraviti metoda koja vraća kopiju postojećeg
 *     kruga, pri čemu izmena kopije ne sme da utiče na originalni krug.
 *  b) Izmeniti metodu main tako da se sve tri kopije prave pomoću te metode
 *     i proveriti da pomeranje kopije ne utiče na original.
 */
public class TestKrug {

	public static void main(String[] args) {
		Krug original = new Krug(new Point(100, 100, Color.BLACK), 50, Color.RED);

		// 1. kopija - korisnik je kliknuo na "Dupliraj"
		Krug kopija1 = new Krug();
		kopija1.getCenter().setX(original.getCenter().getX());
		kopija1.getCenter().setY(original.getCenter().getY());
		kopija1.getCenter().setColor(original.getCenter().getColor());
		kopija1.setRadius(original.getRadius());
		kopija1.setColor(original.getColor());

		// 2. kopija - korisnik je ponovo kliknuo na "Dupliraj"
		Krug kopija2 = new Krug();
		kopija2.getCenter().setX(original.getCenter().getX());
		kopija2.getCenter().setY(original.getCenter().getY());
		kopija2.getCenter().setColor(original.getCenter().getColor());
		kopija2.setRadius(original.getRadius());
		kopija2.setColor(original.getColor());

		// 3. kopija - "brža" varijanta dupliranja kruga
		Krug kopija3 = new Krug(original.getCenter(), original.getRadius(), original.getColor());

		// korisnik pomera treću kopiju
		kopija3.getCenter().setX(300);
		kopija3.setColor(Color.BLUE);

		System.out.println("Original: " + original);
		System.out.println("Kopija 1: " + kopija1);
		System.out.println("Kopija 2: " + kopija2);
		System.out.println("Kopija 3: " + kopija3);
	}

}
