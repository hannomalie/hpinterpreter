package datatypes;

@SuppressWarnings("serial")
public class SchemeFloat extends SchemeExpression implements BuiltInDatatype {
	
	public SchemeFloat(String string) {
		super(string);
	}

	public SchemeFloat() {
	}

	@Override
	public String getIdentifier() {
		return "float";
	}

	@Override
	public String getPattern() {
		return "\\d*\\.\\d*";
	}
	

}
