package datatypes;

import java.util.List;

import javax.swing.tree.DefaultMutableTreeNode;

public class SchemeExpression extends DefaultMutableTreeNode {
	
	private String value;
	
	public SchemeExpression(String value) {
		this.value = value;
	}
	public SchemeExpression() {
	}	
	
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Override
	public String toString() {
		return value;
	}
	
}
