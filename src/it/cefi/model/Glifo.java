package it.cefi.model;

import java.awt.Color;
import java.io.Serializable;

public class Glifo implements Serializable{

	private static final long serialVersionUID = 1L;

	private int posRig;
	private int posCol;
	private Character glifu;
	private Color colorGlifu;
	
	public Glifo() {}
	
	public Glifo(int posRig, int posCol, Character glifu, Color colorGlifu) {
		this.posRig = posRig;
		this.posCol = posCol;
		this.glifu = glifu;
		this.colorGlifu = colorGlifu;
	}
	public int getPosRig() {
		return posRig;
	}
	public void setPosRig(int posRig) {
		this.posRig = posRig;
	}
	public int getPosCol() {
		return posCol;
	}
	public void setPosCol(int posCol) {
		this.posCol = posCol;
	}
	public Character getGlifu() {
		return glifu;
	}
	public void setGlifu(Character glifu) {
		this.glifu = glifu;
	}
	public Color getColorGlifu() {
		return colorGlifu;
	}
	public void setColorGlifu(Color colorGlifu) {
		this.colorGlifu = colorGlifu;
	}
	
	
	

}
