package datatypes;

import main.SchemeUtility;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

@SuppressWarnings("serial")
public class SchemeProcedure extends SchemeSymbol implements BuiltInDatatype {

	private ParsedList params = new ParsedList();
	private SchemeExpression body = new ParsedList();
	private Environment env = new Environment();
	private SchemeUtility su = SchemeUtility.getInstance();
	
	public SchemeProcedure(SchemeExpression params, SchemeExpression body, Environment env) {
		this.params = (ParsedList) params;
		this.body =  body;
		this.env = env;
	}
	
	@Override
	public String getPattern() {
		return "procedure";
	}

	public SchemeExpression process(ParsedList rest, Environment env) throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		
		if (rest.size() != this.params.size()) {
			throw new InvalidParameterCountException(getPattern(), rest, this.params.size(), rest.size());
		} else {
			for (int i = 0; i < rest.size(); i++) {
				try {
					this.env.define(this.params.get(i).getValue(), su.evaluate(rest.get(i), env));
				} catch (ReservedKeyWordException
						| SymbolException e) {

					this.env.update(this.params.get(i).getValue(), su.evaluate(rest.get(i), env));
				}
			}
		}
		return su.evaluate(this.body, this.env);
	}

	@Override
	public String toString() {
		return getPattern() + ": " + params + " - " + body;
	}
	

}
