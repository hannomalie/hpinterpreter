package test;

import junit.framework.Assert;

import org.junit.Test;

import datatypes.Environment;
import datatypes.SchemeEvaluator;
import datatypes.SchemeExpression;
import datatypes.SchemeFloat;
import datatypes.SchemeInt;
import datatypes.SchemeParser;
import datatypes.SchemeString;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class ArithmeticOperationsEvaluationTest {

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();

	@Test
	public void simpleIntPlusEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(+ 1 1)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeInt);
		Assert.assertEquals("2", result.getValue());
	}
	@Test
	public void simpleFloatPlusEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(+ 1.2 1.2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeFloat);
		Assert.assertEquals("2.4", result.getValue());
	}
	@Test
	public void simpleConcatEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(+ \"test\" \"xxx\")");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeString);
		Assert.assertEquals("testxxx", result.getValue());
	}
	@Test(expected=InvalidDataTypeException.class)
	public void stringMinusException() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(- \"test\" \"xxx\")");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
	}

	@Test
	public void simpleMultiplyEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(* 2 2 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeInt);
		Assert.assertEquals("16", result.getValue());
	}
	@Test
	public void simpleDevideEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(/ 4 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeInt);
		Assert.assertEquals("1", result.getValue());
	}
}
