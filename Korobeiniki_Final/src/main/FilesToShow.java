package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

public class FilesToShow extends FatherFiles {

	FilesToShow(String name, String score, String time) {
		// the class extends FatherFiles, so here we can appreciate Herency
		super(name, score, time);
	}

	// Empty constructor, useful to the auxiliary object found in the Scores class,
	// also here we can appreciate polymorphism
	FilesToShow() {

	}

	// this method writes the data

	public void save(PrintWriter writer) {
		writer.println(getName());
		writer.println(getScore());
		writer.println(getTime());
	}

	// this method call the data

	public FilesToShow charge(BufferedReader Almacen1) {

		String aux1;
		String aux2;
		String aux3;
		try {
			aux1 = Almacen1.readLine();
			aux2 = Almacen1.readLine();
			aux3 = Almacen1.readLine();

			return new FilesToShow(aux1, aux2, aux3);
		} catch (IOException e) {
		}
		// in case there no are objects the method return a null object
		return null;
	}

}
