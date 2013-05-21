package test;

import main.SchemeParser;
import main.SchemeUtility;

import org.junit.Assert;
import org.junit.Test;

import datatypes.SchemeExpression;
import datatypes.SchemeList;
import datatypes.SchemeSymbol;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;
import exceptions.SyntaxErrorException;

public class ExpressionTest {

	SchemeParser parser = new SchemeParser();

	@Test
	public void simpleParsing() throws SyntaxErrorException {
		SchemeList result = parser.parseAll("(+ 1 1)");
		System.out.println(result);
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertTrue(result.first() instanceof SchemeList);
		Assert.assertEquals("+", result.first().getList().get(0).getValue());
		System.out.println(result);
	}
	@Test
	public void multipleExpressionsParsing() throws SyntaxErrorException {
		SchemeList result = parser.parseAll("(begin (+ 1 1) (+ 2 2))");
		
		Assert.assertTrue(result instanceof SchemeList);
		Assert.assertEquals("", result.getValue());
		SchemeList beginList = result.first();
		Assert.assertTrue(beginList instanceof SchemeList);
		Assert.assertEquals("begin", beginList.getList().get(0).getValue());
		SchemeList firstPlusList = (SchemeList) result.getList().get(1);
		Assert.assertTrue(firstPlusList instanceof SchemeList);
		Assert.assertEquals("+", firstPlusList.getList().get(0).getValue());
		
	}
	@Test
	public void defineLambdaExpressionsParsing() throws SyntaxErrorException {
		SchemeList defineList = parser.parseAll("(define add (lambda (num1 num2) (+ num1 num2)))");
		
		Assert.assertTrue(defineList instanceof SchemeList);
		Assert.assertEquals("", defineList.getValue());
		Assert.assertEquals("define", defineList.getList().get(0).getValue());
		Assert.assertTrue(defineList.getList().get(2) instanceof SchemeList);
		SchemeList lambdaList = (SchemeList) defineList.getList().get(2);
		Assert.assertEquals("lambda", lambdaList.getList().get(0).getValue());
		Assert.assertTrue(lambdaList.getList().get(1) instanceof SchemeList);

		
	}
	@Test
	public void complexParsing() throws SyntaxErrorException {
		SchemeList dt = parser.parseAll("(+ 1 (+ 1 2))");
		Assert.assertTrue(dt instanceof SchemeList);
		Assert.assertEquals("", dt.getValue());
		Assert.assertTrue(dt.getList().get(0) instanceof SchemeExpression);
		Assert.assertEquals("+", dt.getList().get(0).getValue());
		Assert.assertEquals("1", dt.getList().get(1).getValue());
		Assert.assertTrue(dt.getList().get(2) instanceof SchemeList);
		Assert.assertEquals("+", ((SchemeList) dt.getList().get(2)).getList().get(0).getValue());
		Assert.assertEquals("1", ((SchemeList) dt.getList().get(2)).getList().get(1).getValue());
		Assert.assertEquals("2", ((SchemeList) dt.getList().get(2)).getList().get(2).getValue());
	}

	@Test
	public void quoteEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("(quote a)");
		Assert.assertEquals("a", result.getValue());
	}
//	@Test
//	public void quoteSyntacticSugarEvaluation() throws SymbolNotDefinedException, InvalidParameterCountException {
//		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("'(a)");
//		Assert.assertEquals("(a)", result.getValue());
//	}
	@Test
	public void quoteWithBrackets() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("(quote #(a b c))");
		Assert.assertEquals("#(a b c)", result.getValue());
	}
	@Test
	public void quoteWithBracketsEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("((quote (+ 1 1)))");
		Assert.assertEquals("2", result.getValue());
	}
	@Test
	public void manyQuotesEvaluation() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		SchemeExpression result = SchemeUtility.getInstance().interpretAndReset("((quote (quote (quote (+ 1 1)))))");
		Assert.assertEquals("2", result.getValue());
	}

}
