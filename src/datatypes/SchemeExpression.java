package datatypes;

import javax.swing.tree.DefaultMutableTreeNode;

@SuppressWarnings("serial")
public class SchemeExpression extends DefaultMutableTreeNode {

	private final static SchemeList FALSELIST = new SchemeList();
	private final static SchemeList TRUELIST = new SchemeList();
	private final static SchemeList NIL = new SchemeList();
	
	static {
		TRUELIST.add(new SchemeInt("0"));
	}
	
	private String value = "";
	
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
	
	public String getIdentifier() {
		return "expression";
	}

	@Override
	public String toString() {
		return value;
	}

	public final static SchemeList FALSE() {
		return FALSELIST;
	}
	public final static SchemeList TRUE() {
		return TRUELIST;
	}
	public final static SchemeList NIL() {
		return NIL;
	}
	
}
