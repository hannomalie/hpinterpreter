package main;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import com.alee.managers.tooltip.TooltipManager;

public class Util {
	
	
	public static Icon loadIcon(String name) {

		ImageIcon icon = new ImageIcon("img/" + name, name);
		return (Icon) new ImageIcon(SchemeUtility.getInstance().getClass().getClassLoader().getResource(name));
		//return icon;

	}
	
}
