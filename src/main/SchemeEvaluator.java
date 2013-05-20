package main;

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
import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeFloat;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import datatypes.SchemeString;
import datatypes.SchemeSymbol;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class SchemeEvaluator {
	
	public static String _float = new SchemeFloat().getPattern();
	public static String _int = new SchemeInt().getPattern();
	public static String _symbol = new SchemeSymbol().getPattern();
	public static String _string = new SchemeString().getPattern();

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
				
				return (new PlusOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("-")) {
				
				return (new MinusOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("*")) {
				
				return (new MultiplyOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("/")) {
				
				return (new DevideOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("<=")) {
				
				return (new LessThanEqualOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith(">=")) {
				
				return (new GreaterThanEqualOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("<")) {
				
				return (new LessThanOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith(">")) {
				
				return (new GreaterThanOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("!=")) {
				
				return (new UnEqualsOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("=") || firstTokens.startsWith("equal")) {
				
				return (new EqualsOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("max")) {
				
				return (new MaxOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("min")) {
				
				return (new MinOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("list")) {
				
				return (new ListOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("first") || firstTokens.startsWith("head") || firstTokens.startsWith("car")) {
				
				return (new FirstOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("rest") || firstTokens.startsWith("tail") || firstTokens.startsWith("cdr")) {
				
				return (new RestOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("length")) {
				
				return (new LengthOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("if")) {
				
				return (new IfOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("define")) {
				
				return (new DefineOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("print")) {
				
				return (new PrintOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("set!")) {
				
				return (new SetOperation()).process(rest, env);
				
			} else if (token.matches(_symbol)) {
				return env.lookup(token);
			} 
			
			
		} else {
			throw new InvalidDataTypeException();
		}
		return ex;
	}
	

}
