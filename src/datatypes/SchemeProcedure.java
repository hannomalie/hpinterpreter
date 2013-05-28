package datatypes;

import main.SchemeUtility;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

@SuppressWarnings("serial")
public class SchemeProcedure extends SchemeSymbol implements BuiltInDatatype {

	private SchemeList params = new SchemeList();
	private SchemeExpression body = new SchemeList();
	private Environment env = new Environment();
	private SchemeUtility su = SchemeUtility.getInstance();
	
	public SchemeProcedure(SchemeExpression params, SchemeExpression body, Environment env) {
		this.params = (SchemeList) params;
		this.body =  body;
		this.env = env;
	}
	
	@Override
	public String getPattern() {
		return "procedure";
	}

	public SchemeExpression process(SchemeList params, Environment env) throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		
		if (params.size() != this.params.size()) {
			throw new InvalidParameterCountException(getPattern(), params.getLineNumber(), this.params.size(), params.size());
		} else {
			for (int i = 0; i < params.size(); i++) {
				try {
					this.env.define(this.params.get(i).getValue(), su.evaluate(params.get(i), env));
				} catch (ReservedKeyWordException
						| SymbolException e) {

					this.env.update(this.params.get(i).getValue(), su.evaluate(params.get(i), env));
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
