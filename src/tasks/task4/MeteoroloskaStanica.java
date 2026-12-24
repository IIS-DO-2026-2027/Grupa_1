package tasks.task4;

// Opis zadatka se nalazi u klasi TestMeteoroloskaStanica
public class MeteoroloskaStanica {
	private double temperatura;
	private double vlaznost;

	private MobilnaAplikacija aplikacija;
	private TvPrognoza tvPrognoza;

	public MeteoroloskaStanica(MobilnaAplikacija aplikacija, TvPrognoza tvPrognoza) {
		this.aplikacija = aplikacija;
		this.tvPrognoza = tvPrognoza;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
		aplikacija.prikazi(temperatura, vlaznost);
		tvPrognoza.prikazi(temperatura, vlaznost);
	}

	public void setVlaznost(double vlaznost) {
		this.vlaznost = vlaznost;
		aplikacija.prikazi(temperatura, vlaznost);
		tvPrognoza.prikazi(temperatura, vlaznost);
	}

}
