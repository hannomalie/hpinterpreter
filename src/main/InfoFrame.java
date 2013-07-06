package main;

import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.plaf.basic.BasicInternalFrameTitlePane.CloseAction;

import com.alee.laf.label.WebLabel;
import com.alee.laf.tabbedpane.WebTabbedPane;

public class InfoFrame extends JFrame{
	WebTabbedPane tabbedPane = new WebTabbedPane();
	
	public InfoFrame() {
		this.setSize(800,600);
		this.setDefaultCloseOperation(HIDE_ON_CLOSE);
		tabbedPane.addTab("General Info", new WebLabel("Test"));
		tabbedPane.addTab("Interface", new WebLabel("Test"));
		tabbedPane.addTab("Interpreter Commands", new WebLabel("Test"));
        tabbedPane.setPreferredSize ( new Dimension ( 150, 120 ) );
        tabbedPane.setTabPlacement ( WebTabbedPane.LEFT );
        this.add(tabbedPane);
	}
}
