package main;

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
		return parser.parseAll(input);
		
	}
	

	public SchemeExpression evaluate(SchemeExpression input) {
		return evaluate(input, globalEnvironment);
	}

	public SchemeExpression evaluate(SchemeExpression input, Environment env) {
		try {
			return evaluator.evaluate(input, globalEnvironment);
		} catch (SymbolNotDefinedException | InvalidParameterCountException e) {
			e.printStackTrace();
		}
		return input;
	}
	
	public SchemeExpression interpret(String input) {
		return evaluate(parse(input));
	}
	
	public JTree convert(SchemeList input) {
		return parser.convert(input);
	}

	private void resetEnvironment() {
		globalEnvironment = new Environment();
	}
}
