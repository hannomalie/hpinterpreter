package test.JSTranspilation;

import junit.framework.Assert;
import main.JSTranspiler;
import main.SchemeParser;

import org.junit.Test;

import datatypes.ParsedList;
import exceptions.InvalidParameterCountException;

public class SimpleExpressions {

	JSTranspiler t = new JSTranspiler();
	SchemeParser p = new SchemeParser();

	@Test
	public void testSimpleAddition() {
		ParsedList ast = p.parseAll("(+ 1 1)");
		String jsResult = "";
		try {
			jsResult = t.transpile(ast);
		} catch (InvalidParameterCountException e) {
			e.printStackTrace();
		}
		Assert.assertEquals("1+1", jsResult);
	}
	@Test
	public void testSimpleDefine() {
		ParsedList ast = p.parseAll("(define x 1)");
		String jsResult = "";
		try {
			jsResult = t.transpile(ast);
		} catch (InvalidParameterCountException e) {
			e.printStackTrace();
		}
		Assert.assertEquals("x=1;", jsResult);
	}
	@Test
	public void testComplex() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(define x (+ 1 1))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("x=1+1;", jsResult);
	}
}
