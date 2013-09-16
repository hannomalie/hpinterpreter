package test.JSTranspilation;

import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import junit.framework.Assert;
import main.InterpreterGUI;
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
		Assert.assertEquals("1 + 1", jsResult);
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
		Assert.assertEquals("var x = 1;", jsResult);
	}
	@Test
	public void testComplex() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(define x (+ 1 1))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("var x = 1 + 1;", jsResult);
	}

	@Test
	public void testList() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(list 1 2 3 4)");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("[1, 2, 3, 4]", jsResult);
	}
	@Test
	public void testListDefine() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(define x (list 1 2 3 4))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("var x = [1, 2, 3, 4];", jsResult);
	}
	@Test
	public void testConditional() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(if (< 1 0) (define x 10) (define x 20))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("if ((1 < 0)) { var x = 10; } else { var x = 20; }", jsResult);
	}
	@Test
	public void testLambda() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(lambda (x y) (+ x y))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("function(x, y) { return x + y }", jsResult);
	}
	@Test
	public void testLambdaDefine() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(define bla (lambda (x y) (+ x y)))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("var bla = function(x, y) { return x + y };", jsResult);
	}
	@Test
	public void testLet() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(let (bla) (10))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("bla = 10;", jsResult);
	}
	@Test
	public void testCons() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(cons (1) (list 2 3 4 10))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("[1, 2, 3, 4, 10]", jsResult);
	}
	@Test
	public void testFirst() throws InvalidParameterCountException {
		ParsedList ast = p.parseAll("(first (list 2 3 4 10))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("[2, 3, 4, 10][0]", jsResult);
	}
	@Test
	public void testLength() throws InvalidParameterCountException, ScriptException, NoSuchMethodException {
		ParsedList ast = p.parseAll("(define (x) (length (list 2 3 4 10)))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("var x = [2, 3, 4, 10].length;", jsResult);
		ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
		
		engine.eval(jsResult);
		
		Object obj = engine.get("x");
		Assert.assertEquals("4.0", obj.toString());
	}

	@Test
	public void testRest() throws InvalidParameterCountException, ScriptException, NoSuchMethodException {
		ParsedList ast = p.parseAll("(rest (list 2 3 4 10))");
		String jsResult = "";
		jsResult = t.transpile(ast);
		Assert.assertEquals("[2, 3, 4, 10].slice(1, 4)", jsResult);
	}
	
	
	@Test
	public void testJSExecution() throws InvalidParameterCountException, ScriptException, NoSuchMethodException {
        ScriptEngine engine = new ScriptEngineManager().getEngineByName("JavaScript");
        ParsedList ast = p.parseAll("(define bla (lambda (x y) (+ x y)))");
		String jsResult = "";
		jsResult = t.transpile(ast);

		engine.eval(jsResult);
		
		Object obj = engine.get("bla");
		Invocable inv = (Invocable) engine;
		Object returnValue = inv.invokeFunction("bla", 1, 1);
		Assert.assertEquals("2.0", returnValue.toString());
	}
}
