package LAB3V2;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Iterator;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.IconifyAction;

import igrica.Scene;

public class Simulacija extends Frame{
	Scena scena;
	
	private void popuni() {
		scena.setBackground(scena.pozadina);

		add(scena, BorderLayout.CENTER);
	}
	
	public Simulacija(){
		scena = new Scena(this);
		setBounds(350, 100, 700, 500);
		
		popuni();
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				scena.zavrsi();
				dispose();
			}
		});
		
		scena.requestFocus();
		
		scena.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (scena.pokrenuta && scena.pauzirana) {
					Vektor v1 = new Vektor(e.getX(), e.getY());
					Vektor v2 = Vektor.noviVektor();
					Figura disk = new Disk(v1, v2);
					scena.dodajFiguru(disk);
					scena.repaint();
				}
			}
		});
		
		scena.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int k=e.getKeyCode();
				if (k==32) {
					if(scena.jelPauzirana()) {
						scena.nastavi();
					} else {
						scena.pauziraj();
					}
					
				}
				if (k==27) {
					scena.zavrsi();
					dispose();
				}
			}
		});
		
		setVisible(true);
		
	}
	
	public static void main(String[] args) {
		new Simulacija();
	}
}