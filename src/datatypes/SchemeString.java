package datatypes;

@SuppressWarnings("serial")
public class SchemeString extends SchemeExpression implements BuiltInDatatype {

	public SchemeString(String string) {
		super(string);
	}

	public SchemeString() {
	}

	@Override
	public String getIdentifier() {
		return "string";
	}

	@Override
	public String getPattern() {
		return "\".*\"";
	}
}
