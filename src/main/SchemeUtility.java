package main;

import java.util.regex.Pattern;

import javax.swing.JTree;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class SchemeUtility {

	private static SchemeUtility uniqInstance;
	public final SchemeParser parser = new SchemeParser();
	public final SchemeEvaluator evaluator = new SchemeEvaluator();
	public Environment globalEnvironment = new Environment();
	

	public static synchronized SchemeUtility getInstance() {
    if (uniqInstance == null) {
      uniqInstance = new SchemeUtility();
    }
    return uniqInstance;
	}
	
	private SchemeUtility() {
	}

	public SchemeList parse(String input) {
		String cleanedInput = clean(input);
		return parser.parseAll(cleanedInput);
	}
	

	public SchemeExpression evaluate(SchemeExpression input) throws SymbolNotDefinedException, InvalidParameterCountException {
		return evaluate(input, globalEnvironment);
	}

	public SchemeExpression evaluate(SchemeExpression input, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
		return evaluator.evaluate(input, env);

	}

	public SchemeExpression interpret(String input) throws SymbolNotDefinedException, InvalidParameterCountException {
		return evaluate(parse(input));
	}
	
	public SchemeExpression interpretAndReset(String input) throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression result = interpret(input);
		resetEnvironment();
		return result;
	}
	
	private String clean(String input) {
		return input.replaceAll(Pattern.quote("'("), "(quote "); // Syntactic sugar for quote builtin function
	}
	
	public JTree convert(SchemeList input) {
		return parser.convert(input);
	}

	public void resetEnvironment() {
		globalEnvironment = new Environment();
	}
}
