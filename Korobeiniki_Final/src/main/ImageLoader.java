
package main;

//Esta clase utiliza el BufferedImage y carga las imagenes, se le pasa como parametro a los metodos el string de las direcciones
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class ImageLoader {

	// este metodo carga las imagenes
	public static BufferedImage loadImage(String path) {
		try {
			return ImageIO.read(ImageLoader.class.getResource(path));
		} catch (IOException e) {
			e.printStackTrace();
			System.exit(1);
		}
		return null;

	}

	// Este metodo carga el sonido
	public static Clip LoadSound(String direction) {
		try {
			Clip clip = AudioSystem.getClip();
			clip.open(AudioSystem.getAudioInputStream(ImageLoader.class.getResource(direction)));
			return clip;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
