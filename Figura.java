package LAB3V2;

import java.awt.Color;
import java.awt.Graphics;

public class Figura {
	private Vektor polozaja;
	private Vektor pomeraja;
	private int r;
	
	public Figura(Vektor pol, Vektor pom) {
		this(pol, pom, 20);
	}
	
	public Figura(Vektor pol, Vektor pom, int r) {
		polozaja=pol;
		pomeraja=pom;
		this.r=r;
	}
	
	public Vektor dohvPolozaj() {return polozaja;}
	public Vektor dohvPomeraj() {return pomeraja;}
	public int dohvPoluprecnik() {return r;}
	
	public boolean unutarKruznice(Vektor v) {
		return (polozaja.udaljenost(v))<=r;
	}
	
	public boolean preklapa(Figura f) {
		return (polozaja.udaljenost(f.polozaja)) <= (r+f.r);
	}
	
	public Color dohvBoju() {return Color.BLACK;}
	public void iscrtaj(Graphics g) {}
}
