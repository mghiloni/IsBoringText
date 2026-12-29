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

	public static void seeYou(int riga, int colonna, Character z, Color indexColor) {

		if (pattern.isEmpty() || pattern.get(posto - 1).getPosRig() != riga
				|| pattern.get(posto - 1).getPosCol() != colonna) {

			pattern.add(new Glifo(riga, colonna, z, indexColor));

			posto++;
		}

	}

	public static void salvaScrittura() {

		// String name = String.valueOf(LocalDateTime.now().getSecond());
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("dati.bin"))) {
			out.writeObject(pattern);

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void salvaFoglio(Tabella tab) {
		System.out.println("Inizio salvataggio");

		List<Glifo> pat = new ArrayList<>();

		for (int i = 0; i < tab.getRowCount(); i++) {

			for (int j = 0; j < tab.getColumnCount(); j++) {

				Glifo g = new Glifo(i, j, (Character) tab.getValueAt(i, j), Color.ORANGE);

				pat.add(g);

			}
		}

		// String name = String.valueOf(LocalDateTime.now().getSecond());
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("foglio.bin"))) {
			out.writeObject(pat);

		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.print("Fine salvataggio");

	}

	@SuppressWarnings("unchecked")
	public static List<Glifo> caricoScrittura(String name) {

		List<Glifo> caricati = null;
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(name))) {
			caricati = (List<Glifo>) in.readObject();

		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return caricati;

	}

}
