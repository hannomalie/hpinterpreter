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

public class ListOperationsTest {

	SchemeParser parser = new SchemeParser();
	SchemeEvaluator evaluator = new SchemeEvaluator();
	
	@Test
	public void buildList() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(list 4 2 2)");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		SchemeList numberList = ((SchemeList) result);
		Assert.assertEquals(3, numberList.size());
		Assert.assertTrue(numberList.get(0) instanceof SchemeInt);
		Assert.assertEquals("4", ((SchemeList) result).get(0).getValue());
	}
	
	@Test
	public void firstEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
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
	public void restEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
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
	public void lengthEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(length (list 4 2 1))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeInt);
		Assert.assertEquals("3", result.getValue());
	}
	@Test
	public void consEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(cons 4 (list 2 1))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(3, ((SchemeList) result).getList().size());
	}
	@Test
	public void consEvaluation2() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(cons 4 (cons 2 (list 1)))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(3, ((SchemeList) result).getList().size());
	}
	@Test
	public void nilEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression ex = parser.parseAll("(cons 4 (cons 2 (nil)))");
		SchemeExpression result = evaluator.evaluate(ex, new Environment());
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals(2, ((SchemeList) result).getList().size());
	}
	@Test
	public void nilEvaluation2() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("(nil)");
		Assert.assertEquals(0, ((SchemeList) result).getList().size());
	}

}
