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
import exceptions.SymbolNotDefinedException;

public class ComparisonOperationsTest {
	

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();

	@Test
	public void simpleLessThanEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(< 1 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(result, SchemeExpression.TRUE());
	}
	@Test(expected=InvalidParameterCountException.class)
	public void lessThanException() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(< 1 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
	}

	@Test
	public void simpleGreaterThanEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(> 1 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(result, SchemeExpression.FALSE());
	}
	@Test
	public void simpleGreaterThanEqualEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(>= 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(result, SchemeExpression.TRUE());
	}
	@Test
	public void simpleEqualsEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(= 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(result, SchemeExpression.TRUE());
	}
}
