package datatypes;

@SuppressWarnings("serial")
public class SchemeInt extends SchemeExpression implements BuiltInDatatype {

	public SchemeInt(String string) {
		super(string);
	}

	public SchemeInt() {
	}

	@Override
	public String getIdentifier() {
		return "int";
	}


	@Override
	public String getPattern() {
		return "\\d+";
	}
}
