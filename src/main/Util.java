package main;

import java.io.File;
import java.io.InputStream;
import java.util.Map;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

import com.alee.managers.tooltip.TooltipManager;

public class Util {
	
	
	public static Icon loadIcon(String name) {

		ImageIcon icon = new ImageIcon("img/" + name, name);
		return (Icon) new ImageIcon(SchemeUtility.getInstance().getClass().getClassLoader().getResource(name));
		//return icon;
	}
	
	public static String loadTextFileAsString(String name) {
		InputStream in = SchemeUtility.getInstance().getClass().getClassLoader().getResourceAsStream(name);
//		InputStream in = this.getClass().getResourceAsStream("/SomeTextFile.txt");
		return convertStreamToString(in);
	}
	
	static String convertStreamToString(java.io.InputStream is) {
	    java.util.Scanner s = new java.util.Scanner(is).useDelimiter("\\A");
	    return s.hasNext() ? s.next() : "";
	}
	
	static TableModel toTableModel(Map<?,?> map) {
	    DefaultTableModel model = new DefaultTableModel(
	        new Object[] { "Key", "Value" }, 0
	    );
	    for (Map.Entry<?,?> entry : map.entrySet()) {
	        model.addRow(new Object[] { entry.getKey(), entry.getValue() });
	    }
	    return model;
	}
	
}
