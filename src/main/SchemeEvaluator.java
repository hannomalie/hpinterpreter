package main;

import java.util.Date;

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
import datatypes.SchemeProcedure;
import datatypes.SchemeQuote;
import datatypes.SchemeString;
import datatypes.SchemeSymbol;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

public class SchemeEvaluator {
	
	private boolean isDebug = false;
	
	public static String _float = new SchemeFloat().getPattern();
	public static String _int = new SchemeInt().getPattern();
	public static String _symbol = new SchemeSymbol().getPattern();
	public static String _string = new SchemeString().getPattern();

	public SchemeExpression evaluate(SchemeExpression ex, Environment env) throws SymbolException, ReservedKeyWordException, InvalidParameterCountException {
		String token = ex.getValue();
		
		if (token.matches(_float)) {
			debug(token + " matches float");
			return new SchemeFloat(token);
		} else if (token.matches(_int)) {
			debug(token + " matches int");
			return new SchemeInt(token);
		} else if (token.matches(_string)) {
			debug(token + " matches string");
			return new SchemeString(token);
		} else if (token.matches(_symbol)) {
			debug(token + " matches symbol and looked up");
			return evaluate(env.lookup(token, ex), env);
		} else if (ex instanceof SchemeQuote) {
			debug(token + " is quote");
			return evaluate(((SchemeQuote) ex).getQuotedExpression(), env);
		} else {

			SchemeList first = ((SchemeList) ex).first();
			String firstTokens = first.getList().get(0).getValue();
			SchemeList rest = ((SchemeList) ex).rest();

			if (firstTokens.startsWith("+")) {
				debug(firstTokens + " is plus");
				return (new PlusOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("-")) {
				debug(firstTokens + " is minus");
				return (new MinusOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("*")) {
				debug(firstTokens + " is multiply");
				return (new MultiplyOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("/")) {
				debug(firstTokens + " is devide");
				return (new DevideOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("<=")) {
				debug(firstTokens + " is <=");
				return (new LessThanEqualOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith(">=")) {
				debug(firstTokens + " is >=");
				return (new GreaterThanEqualOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("<")) {
				debug(firstTokens + " is <");
				return (new LessThanOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith(">")) {
				debug(firstTokens + " is >");
				return (new GreaterThanOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("!=")) {
				debug(firstTokens + " is !=");
				return (new UnEqualsOperation(this)).process(rest, env);
				
			} else if (firstTokens.startsWith("=") || firstTokens.startsWith("equal")) {
				debug(firstTokens + " is =");
				return (new EqualsOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("max")) {
				debug(firstTokens + " is max");
				return (new MaxOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("min")) {
				debug(firstTokens + " is min");
				return (new MinOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("list")) {
				debug(firstTokens + " is list");
				return (new ListOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("first") || firstTokens.startsWith("head") || firstTokens.startsWith("car")) {
				debug(firstTokens + " is first");
				return (new FirstOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("rest") || firstTokens.startsWith("tail") || firstTokens.startsWith("cdr")) {
				debug(firstTokens + " is rest");
				return (new RestOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("length")) {
				debug(firstTokens + " is length");
				return (new LengthOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("if")) {
				debug(firstTokens + " is if");
				return (new IfOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("define")) {
				debug(firstTokens + " is define");
				return (new DefineOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("print")) {
				debug(firstTokens + " is print");
				return (new PrintOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("set!")) {
				debug(firstTokens + " is set!");
				return (new SetOperation()).process(rest, env);
				
			} else if (firstTokens.startsWith("lambda")) {
				debug(firstTokens + " is lambda");
				SchemeExpression lambdaParams = rest.get(0);
				SchemeExpression lambdaBody = rest.get(1);
				SchemeProcedure lambda = new SchemeProcedure(lambdaParams, lambdaBody, new Environment(env));
				return lambda;
				
			} else if (firstTokens.startsWith("let")) {
				debug(firstTokens + " is let");
				if (rest.size() != 3) {
					throw new InvalidParameterCountException(ex.getValue(), ex.getLineNumber(), 3, rest.size());
				} else {
					SchemeList defines = (SchemeList) rest.get(0);
					SchemeList values = (SchemeList) rest.get(1);
					
					for (int i = 0; i < defines.size(); i++) {
						//SchemeList pair = (SchemeList) evaluate(((SchemeList) def), env);
						env.define(defines.get(i).getValue(), evaluate(values.get(i), env));
					}
					
					return evaluate(rest.get(2), env);
				}
				
			} else if (firstTokens.startsWith("quote")) {
				debug(firstTokens + " is quote");
				return new SchemeQuote(rest);
				
			} else if (firstTokens.matches(_symbol)) {
				debug(firstTokens + " is symbol and looked up");
				SchemeExpression symbol = env.lookup(firstTokens, first);
				if (symbol instanceof SchemeProcedure) {
					return ((SchemeProcedure) symbol).process(rest, env);
				}
				return evaluate(symbol, env);
			} else {
				SchemeExpression toEvaluate = evaluate(first.get(0), env);
				return evaluate(toEvaluate, env);
			}
			
			
		}
	}

	private void debug(String string) {
		SchemeUtility.getInstance().debug(string);
	}
	
}
