package main;

import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Util {
	public static Icon loadIcon(String name) {

		return new ImageIcon("img/" + name, name);

	}
}
