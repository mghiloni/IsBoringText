package it.cefi.model;

import java.awt.Color;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.util.ArrayList;
import java.util.List;

public abstract class SpyYou {

	static List<Glifo> pattern = new ArrayList<>();
	
	static int posto = 0;
	
	

	public static void seeYou(int riga, int colonna, char z, Color indexColor) {



		if (pattern.isEmpty() || pattern.get(posto - 1).getPosRig() != riga || pattern.get(posto - 1).getPosCol()  != colonna ) {

			pattern.add(new Glifo(riga,colonna,z,indexColor));

			posto++;
		}

	}

	public static void salvaScrittura() {

		//String name = String.valueOf(LocalDateTime.now().getSecond());
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("dati.bin"))) {
			out.writeObject(pattern);

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@SuppressWarnings("unchecked")
	public static List<Glifo> caricoScrittura(String name) {

		List<Glifo> caricati = null;
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("dati.bin"))) {
			caricati = (List<Glifo>) in.readObject();

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return caricati;

	}

}
