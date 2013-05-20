package datatypes;

import builtins.DefineOperation;
import builtins.DevideOperation;
import builtins.EqualsOperation;
import builtins.FirstOperation;
import builtins.GreaterThanEqualOperation;
import builtins.GreaterThanOperation;
import builtins.IfOperation;
import builtins.LengthOperation;
import builtins.LessThanEqualOperation;
import builtins.LessThanOperation;
import builtins.ListOperation;
import builtins.MaxOperation;
import builtins.MinOperation;
import builtins.MinusOperation;
import builtins.MultiplyOperation;
import builtins.PlusOperation;
import builtins.PrintOperation;
import builtins.RestOperation;
import builtins.SetOperation;
import builtins.UnEqualsOperation;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class SchemeEvaluator {
	
	public String _float = new SchemeFloat().getPattern();
	public String _int = new SchemeInt().getPattern();
	public String _symbol = new SchemeSymbol().getPattern();
	public String _string = new SchemeString().getPattern();

	public SchemeExpression evaluate(SchemeExpression ex, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
		String token = ex.getValue();
		
		if (token.matches(_float)) {
			return new SchemeFloat(token);
		} else if (token.matches(_int)) {
			return new SchemeInt(token);
		} else if (token.matches(_string)) {
			return new SchemeString(token);
		} else if (token.matches(_symbol)) {
			return evaluate(env.lookup(token), env);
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
				
			} else if (firstTokens.startsWith("!=")) {
				
				return (new UnEqualsOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("=") || firstTokens.startsWith("equal")) {
				
				return (new EqualsOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("max")) {
				
				return (new MaxOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("min")) {
				
				return (new MinOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("list")) {
				
				return (new ListOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("first") || firstTokens.startsWith("head") || firstTokens.startsWith("car")) {
				
				return (new FirstOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("rest") || firstTokens.startsWith("tail") || firstTokens.startsWith("cdr")) {
				
				return (new RestOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("length")) {
				
				return (new LengthOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("if")) {
				
				return (new IfOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("define")) {
				
				return (new DefineOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("print")) {
				
				return (new PrintOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("set!")) {
				
				return (new SetOperation(this)).process(rest, env);
				
			} else if (token.matches(_symbol)) {
				return env.lookup(token);
			} 
			
			
		} else {
			throw new InvalidDataTypeException();
		}
		return ex;
	}
	

}
