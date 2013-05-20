package test;

import junit.framework.Assert;
import main.SchemeEvaluator;
import main.SchemeParser;
import main.SchemeUtility;

import org.junit.Test;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import datatypes.SchemeProcedure;
import datatypes.SchemeSymbol;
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
		SchemeUtility su = SchemeUtility.getInstance();
		SchemeExpression ex = su.interpret("(define a 10)");
		SchemeExpression symbolList = su.interpret("(print a)");
		su.resetEnvironment();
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
	@Test
	public void lambdaEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeUtility su = SchemeUtility.getInstance();
		SchemeExpression parsed = su.parse("(define test (lambda (num1 num2) (+ num1 num2)))");
		SchemeExpression evaluated = su.evaluate(parsed);
		Assert.assertTrue(evaluated instanceof SchemeList);
		su.globalEnvironment.contains("test");
		SchemeExpression resultOfAddition = su.interpret("(test 1 2)");
		SchemeExpression resultOfAddition2 = su.interpret("(test 4.1 2.2)");
		Assert.assertTrue(resultOfAddition instanceof SchemeInt);
		Assert.assertEquals("3",  resultOfAddition.getValue());
		Assert.assertEquals("6.3", resultOfAddition2.getValue());
		su.resetEnvironment();
	}
	@Test
	public void lambdaShortSyntaxEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeUtility su = SchemeUtility.getInstance();
		SchemeExpression parsed = su.parse("(define (test num1 num2) (+ num1 num2))");
		SchemeExpression evaluated = su.evaluate(parsed);
		Assert.assertTrue(evaluated instanceof SchemeList);
		su.globalEnvironment.contains("test");
		SchemeExpression resultOfAddition = su.interpret("(test 1 2)");
		SchemeExpression resultOfAddition2 = su.interpret("(test 4.1 2.2)");
		Assert.assertTrue(resultOfAddition instanceof SchemeInt);
		Assert.assertEquals("3",  resultOfAddition.getValue());
		Assert.assertEquals("6.3", resultOfAddition2.getValue());
		su.resetEnvironment();
	}
}
