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
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

public class EnvironmentTest {

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();

	@Test
	public void simpleEnvironment() throws SymbolException, ReservedKeyWordException {
		Environment env = new Environment();
		env.define("test", new SchemeExpression());
		env.define("test2", new SchemeExpression());
		System.out.println(env);
		Assert.assertTrue(env.contains("test"));
	}
	@Test
	public void nestedEnvironment() throws SymbolException, ReservedKeyWordException, SymbolException {
		Environment parentEnv = new Environment();
		Environment testEnv = new Environment(parentEnv);
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		Assert.assertTrue(testEnv.contains("test"));
		Assert.assertNotSame(null, testEnv.lookup("test", ex));
		Assert.assertEquals(ex, testEnv.lookup("test", ex));
	}
	@Test(expected=SymbolException.class)
	public void alreadyDefined() throws SymbolException, ReservedKeyWordException, SymbolException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.define("test", ex);
	}
	@Test(expected=SymbolException.class)
	public void notDefined() throws SymbolException, ReservedKeyWordException, SymbolException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.lookup("testxxx", ex);
	}

	@Test
	public void simpleDefineEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeUtility su = SchemeUtility.getInstance();
		SchemeExpression ex = su.interpret("(define a 10)");
		SchemeExpression symbolList = su.interpret("(print a)");
		su.resetEnvironment();
	}
	@Test
	public void simpleSetEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(list (define a 10) (set! a 11) (print a))");
		Environment root = new Environment();
		SchemeExpression result = evaluator.evaluate(ex, root);
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertTrue(root.contains("a"));
		System.out.println(root);
	}
	@Test
	public void lambdaEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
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
	public void lambdaShortSyntaxEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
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

	@Test
	public void letEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = SchemeUtility.getInstance().interpretAndReset("(let (x y z) (1 2 3) (* x y z))");
		Assert.assertEquals("6", ex.getValue());
	}
	@Test
	public void letEvaluation2() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = SchemeUtility.getInstance().interpretAndReset("(let (x y z) ((+ 1 1) 3 4) (* (+ x x) y z))");
		Assert.assertEquals("48", ex.getValue());
	}
	@Test
	public void complexEnvironmentLoops() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeUtility.getInstance().interpret("(define (times count) (if (!= count 0) ((times (- count 1))) ((print \"fertig\"))))");
		SchemeUtility.getInstance().interpret("(times 5)");
		SchemeUtility.getInstance().resetEnvironment();
	}
	

	@Test
	public void setEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeUtility.getInstance().interpret("(define a 10)");
		SchemeUtility.getInstance().interpret("(set! a 20)");
		SchemeExpression a = SchemeUtility.getInstance().interpret("(a)");
		Assert.assertEquals("20", a.getValue());
		SchemeUtility.getInstance().resetEnvironment();
	}
	
}
