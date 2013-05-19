package datatypes;

import builtins.DevideOperation;
import builtins.EqualsOperation;
import builtins.GreaterThanEqualOperation;
import builtins.GreaterThanOperation;
import builtins.LessThanEqualOperation;
import builtins.LessThanOperation;
import builtins.MinusOperation;
import builtins.MultiplyOperation;
import builtins.PlusOperation;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class SchemeEvaluator {
	
	private String _float = new SchemeFloat().getPattern();
	private String _int = new SchemeInt().getPattern();
	private String _symbol = new SchemeSymbol().getPattern();
	private String _string = new SchemeString().getPattern();

	public SchemeExpression evaluate(SchemeExpression ex, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
		String token = ex.getValue();
		
		if (token.matches(_float)) {
			return new SchemeFloat(token);
		} else if (token.matches(_int)) {
			return new SchemeInt(token);
		} else if (token.matches(_string)) {
			return new SchemeString(token);
		} else if (token.matches(_symbol)) {
			return env.lookup(token);
		} else if (ex instanceof SchemeList) {

			SchemeList first = ((SchemeList) ex).first();
			String firstTokens = first.getList().get(0).getValue();
			SchemeList rest = ((SchemeList) ex).rest();

			if (firstTokens.startsWith("+")) {
				
				return (new PlusOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("-")) {
				
				return (new MinusOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("*")) {
				
				return (new MultiplyOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("/")) {
				
				return (new DevideOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("<=")) {
				
				return (new LessThanEqualOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith(">=")) {
				
				return (new GreaterThanEqualOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("<")) {
				
				return (new LessThanOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith(">")) {
				
				return (new GreaterThanOperation(this)).process(rest, env);
				
			}  else if (firstTokens.startsWith("=")) {
				
				return (new EqualsOperation(this)).process(rest, env);
				
			} 
			
			
		} else {
			throw new InvalidDataTypeException();
		}
		return ex;
	}
	

}
