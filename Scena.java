package LAB3V2;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Panel;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.text.TabStop;

import LAB3V1.Parcela;

public class Scena extends Canvas implements Runnable{
	Simulacija simulacija;
	Thread nit;
	Color pozadina = Color.GRAY;
	ArrayList<Figura> figure;
	public boolean pokrenuta=false;
	public boolean pauzirana=false;
	
	public Scena(Simulacija sim) {
		simulacija = sim;
		figure = new ArrayList<>();
		this.nit = new Thread(this);
		pokreni();
	}
	
	public boolean radi() {return pokrenuta;}
	public boolean jelPauzirana() {return pauzirana;}
	
	public void dodajFiguru(Figura f) {
		if (!(figure.isEmpty())) {
			for (Figura figura : figure) {
		        if (f.preklapa(figura)) {
		            return;
		        }
			}
		}
		if(udaraOIvicu(f)==0) {
			figure.add(f);
		}
		
	}
	
	public synchronized void pokreni() {
		pokrenuta = true;
		nit.start();
		}
	
	public synchronized void pauziraj() {
		pauzirana = true;
		repaint();
		}

    public synchronized void nastavi() {
    	pauzirana = false;
    	repaint();
    	}

    public synchronized void zavrsi() {
    	pokrenuta = false;
    	nit.interrupt();}
	
		
	
	public void paint(Graphics g) {
        setBackground(pozadina);
        
        for (Figura figura : figure) {
            figura.iscrtaj(g);
        }
        if(pauzirana) {
            Font font = new Font("Comic Sans MS", Font.BOLD, 50);
            g.setFont(font);
            FontMetrics fm = g.getFontMetrics();
            int textWidth = fm.stringWidth("PAUZA");
            int x = (getWidth() - textWidth) / 2;
            int y = getHeight() / 2;
            g.setColor(Color.BLACK);
            g.drawString("PAUZA", x, y);
        }
	}

	@Override
	public void run() {
		try {
			while(!nit.isInterrupted() && radi()) {
				nit.sleep(100);
				while(!pauzirana) {
					nit.sleep(100);
					for (Figura figura : figure) {
						int flag=udaraOIvicu(figura);
						if(flag!=0) {
							promeniSmer(figura, flag);
						}
						flag=sudar(figura);
						Vektor noviVektor= figura.dohvPomeraj().odrediJedinicniVektor();
						double novox = noviVektor.dohvX()*3;
						double novoy = noviVektor.dohvY()*3;
						novox += figura.dohvPolozaj().dohvX();
						novoy += figura.dohvPolozaj().dohvY();
						figura.dohvPolozaj().postaviX(novox);
						figura.dohvPolozaj().postaviY(novoy);
						
					}
					repaint();
				}
				while(pauzirana) {
					nit.sleep(1000);
				}
			}
		} catch (InterruptedException e) {
			nit.interrupt();
		}
	}

	private int sudar(Figura figura) {
		for (Figura ostale : figure) {
			if(figura.preklapa(ostale) && figura!=ostale) {
				Vektor temp = new Vektor(figura.dohvPomeraj().dohvX(), figura.dohvPomeraj().dohvY());
				figura.dohvPomeraj().postaviX(ostale.dohvPomeraj().dohvX());
				figura.dohvPomeraj().postaviY(ostale.dohvPomeraj().dohvY());
				ostale.dohvPomeraj().postaviX(temp.dohvX());
				ostale.dohvPomeraj().postaviY(temp.dohvY());
			}
		}
		return 0;
	}

	private void promeniSmer(Figura figura, int flag) {
		Vektor v=figura.dohvPomeraj();
		switch(flag) {
			case 1:{
				double novo=v.dohvX();
				v.postaviX(-1*novo);
				break;
			}
			case 2:{
				double novo=v.dohvX();
				v.postaviX(-1*novo);
				break;
			}
			case 3:{
				double novo=v.dohvY();
				v.postaviY(-1*novo);
				break;
			}
			case 4:{
				double novo=v.dohvY();
				v.postaviY(-1*novo);
				break;
			}
		}
		
	}

	private int udaraOIvicu(Figura f) {
		if((f.dohvPolozaj().dohvX() - f.dohvPoluprecnik()) <0) {
			return 1; //leva strana
		}else if(f.dohvPolozaj().dohvX() + f.dohvPoluprecnik() > getWidth()){
			return 2; //desna strana
		} else if((f.dohvPolozaj().dohvY() - f.dohvPoluprecnik()) <0) {
			return 3; //gore
		}else if(f.dohvPolozaj().dohvY() + f.dohvPoluprecnik() > getHeight()) {
			return 4; //dole
		}
		return 0;
	}
}


