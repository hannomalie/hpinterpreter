package main;

import java.util.concurrent.CopyOnWriteArrayList;

import javax.swing.table.AbstractTableModel;

import datatypes.Environment;
import datatypes.SchemeExpression;

public class EnvironmentTableModel extends AbstractTableModel {
	String[] columnNames = {"Key", "Value"};
	private Environment env;

	public Environment getEnv() {
		return env;
	}

	public void setEnv(Environment env) {
		try {
			this.env = env;
		} catch (Exception e) {
			this.env = new Environment();
		}
	}

	public EnvironmentTableModel(InterpreterGUI gui) {
		try {
			env = gui.schemeUtility.globalEnvironment;	
		} catch (Exception e) {
			env = new Environment();
		}
	}
	public EnvironmentTableModel(InterpreterGUI gui, Environment env) {
		try {
			this.env = env;
		} catch (Exception e) {
			env = new Environment();
		}
	}

    public String getColumnName(int col) {
        return columnNames[col];
    }
    
	@Override
	public int getColumnCount() {
		return 2;
	}

	@Override
	public int getRowCount() {
		return env.getEnv().size();
	}

	@Override
	public Object getValueAt(int arg0, int arg1) {
		if (arg1 == 0) {
			return String.valueOf(arg0);
		} else {
			return env.getEnv().get(arg0);
		}
	}

}
