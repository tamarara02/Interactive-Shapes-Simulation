package LAB3V2;

import java.awt.Color;
import java.awt.Graphics;

public class Disk extends Figura {

	public Disk(Vektor pol, Vektor pom) {
		super(pol, pom);
	}
	
	public Disk(Vektor pol, Vektor pom, int r) {
		super(pol, pom, r);
	}
	
	@Override
	public Color dohvBoju() {return Color.BLUE;}
	
	@Override
	public void iscrtaj(Graphics g) {
	    int centerX = (int) dohvPolozaj().dohvX();
	    int centerY = (int) dohvPolozaj().dohvY();
	    int sideLength = dohvPoluprecnik() * 2;
	    int halfSide = sideLength / 2;
	    int rotationAngle = 45; // Angle in degrees

	    int[] xPoints = new int[8];
	    int[] yPoints = new int[8];

	    for (int i = 0; i < 8; i++) {
	        double angleRad = Math.toRadians((45 * i) + rotationAngle);
	        xPoints[i] = centerX + (int) (Math.cos(angleRad) * halfSide);
	        yPoints[i] = centerY + (int) (Math.sin(angleRad) * halfSide);
	    }

	    g.setColor(dohvBoju());
	    g.fillPolygon(xPoints, yPoints, 8);
	}
}
