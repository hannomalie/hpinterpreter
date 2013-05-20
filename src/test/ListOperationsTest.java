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

public class ListOperationsTest {

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();
	
	@Test
	public void buildList() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(list 4 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		SchemeList numberList = ((SchemeList) result);
		Assert.assertEquals(3, numberList.size());
		Assert.assertTrue(numberList.get(0) instanceof SchemeInt);
		Assert.assertEquals("4", ((SchemeList) result).get(0).getValue());
	}
	
	@Test
	public void firstEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(first (list 4 2 2))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		SchemeList numberList = ((SchemeList) result);
		Assert.assertTrue(numberList instanceof SchemeList);
		Assert.assertEquals(1, numberList.size());
		Assert.assertTrue(numberList.get(0) instanceof SchemeInt);
		Assert.assertEquals("4", ((SchemeList) result).get(0).getValue());
	}

	@Test
	public void restEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(rest (list 4 2 1))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		SchemeList numberList = ((SchemeList) result);
		Assert.assertTrue(numberList instanceof SchemeList);
		Assert.assertEquals(2, numberList.size());
		Assert.assertTrue(numberList.get(0) instanceof SchemeInt);
		Assert.assertEquals("2", ((SchemeList) result).get(0).getValue());
		Assert.assertTrue(numberList.get(1) instanceof SchemeInt);
		Assert.assertEquals("1", ((SchemeList) result).get(1).getValue());
	}
	@Test
	public void lengthEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
		SchemeExpression ex = parser.parseAll("(length (list 4 2 1))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeInt);
		Assert.assertEquals("3", result.getValue());
	}

}
