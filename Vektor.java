package LAB3V2;

import org.ietf.jgss.Oid;

public class Vektor {
	private double x;
	private double y;
	
	public Vektor(double x, double y) {
		this.x=x;
		this.y=y;
	}
	
	public void postaviX(double x) {this.x=x;}
	public void postaviY(double y) {this.y=y;}
	public double dohvX() {return x;}
	public double dohvY() {return y;}
	
	public Vektor odrediJedinicniVektor() {
		double m = Math.sqrt(x*x+y*y);
		return new Vektor(x/m, y/m);
	}
	
	public static Vektor noviVektor() {
		double x=0;
		double y=0;
		while(x==0 || y==0) {
			x=(Math.random()*2-1);
			y=(Math.random()*2-1);
		}
		return new Vektor(x, y);
	}
	
	public double udaljenost(Vektor drugi) {
		double rx = drugi.x-x;
		double ry = drugi.y-y;
		return Math.sqrt(rx*rx+ry*ry);
	}
}
