package test;

import junit.framework.Assert;

import main.SchemeUtility;

import org.junit.Test;

import datatypes.SchemeExpression;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

public class SaschasMengenTest {

	SchemeUtility util = SchemeUtility.getInstance();
	
	@Test
	public void simpleMenge() throws SymbolException, InvalidParameterCountException, ReservedKeyWordException {
		util.resetEnvironment();
		String input1 ="(define (singletonSet x) (lambda (y) (= y x)))";
		String input2 ="(define (contains set_ y) (set_ y))";
		String input3 = "(begin " +
                "(define s1 (singletonSet 1)) " +
                "(define s2 (singletonSet 2)) " +
                "(define s3 (lambda (x) (and (>= x 5) (<= x 15))))" +
                "(define s4 (lambda (x) (and (<= x -5) (>= x -15))))" +
              ")";
		
		String test1 = "(contains s1 1)";
		String test2 = "(contains s2 2)";
		String test3 = "(contains s3 5)";
		String test4 = "(contains s4 -5)";
		String test5 = "(contains s4 -22)";

		util.interpret(input1);
		util.interpret(input2);
		util.interpret(input3);
		util.setDebug(true);

		Assert.assertEquals(SchemeExpression.TRUE(), util.interpret(test1));
//		Assert.assertEquals(SchemeExpression.TRUE(), util.interpret(test2));
//		Assert.assertEquals(SchemeExpression.TRUE(), util.interpret(test3));
//		Assert.assertEquals(SchemeExpression.TRUE(), util.interpret(test4));
//		Assert.assertEquals(SchemeExpression.FALSE(), util.interpret(test5));
		
	}

}
