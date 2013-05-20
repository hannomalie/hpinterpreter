package test;

import junit.framework.Assert;

import org.junit.Test;

import datatypes.Environment;
import datatypes.SchemeEvaluator;
import datatypes.SchemeExpression;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import datatypes.SchemeParser;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class EnvironmentTest {

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();

	@Test
	public void simpleEnvironment() throws SymbolAlreadeDefinedException, ReservedKeyWordException {
		Environment env = new Environment();
		env.define("test", new SchemeExpression());
		env.define("test2", new SchemeExpression());
		System.out.println(env);
		Assert.assertTrue(env.contains("test"));
	}
	@Test
	public void nestedEnvironment() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		Environment testEnv = new Environment(parentEnv);
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		Assert.assertTrue(testEnv.contains("test"));
		Assert.assertNotSame(null, testEnv.lookup("test"));
		Assert.assertEquals(ex, testEnv.lookup("test"));
	}
	@Test(expected=SymbolAlreadeDefinedException.class)
	public void alreadyDefined() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.define("test", ex);
	}
	@Test(expected=SymbolNotDefinedException.class)
	public void notDefined() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.lookup("testxxx");
	}

	@Test
	public void simpleDefineEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(list (define a 10) (print (+ a 1)))");
		Environment root = new Environment();
		SchemeExpression result = evaluator.evaluate(ex, root);
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertTrue(root.contains("a"));
		System.out.println(root);
	}
	@Test
	public void simpleSetEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(list (define a 10) (set! a 11) (print a))");
		Environment root = new Environment();
		SchemeExpression result = evaluator.evaluate(ex, root);
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertTrue(root.contains("a"));
		System.out.println(root);
	}
}
