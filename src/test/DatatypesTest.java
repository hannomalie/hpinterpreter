package test;

import org.junit.Assert;
import org.junit.Test;

import datatypes.SchemeFloat;
import datatypes.SchemeInt;
import datatypes.SchemeString;
import datatypes.SchemeSymbol;

public class DatatypesTest {

	@Test
	public void floatPattern() {
		SchemeFloat _float = new SchemeFloat("44.10");
		Assert.assertTrue(_float.getValue().matches(_float.getPattern()));
		Assert.assertFalse("44".matches(_float.getPattern()));
	}
	@Test
	public void intPattern() {
		SchemeInt _int = new SchemeInt("10");
		Assert.assertTrue(_int.getValue().matches(_int.getPattern()));
		Assert.assertFalse("44.1".matches(_int.getPattern()));
	}
	@Test
	public void stringPattern() {
		SchemeString _string = new SchemeString("\"test\"");
		Assert.assertTrue(_string.getValue().matches(_string.getPattern()));
		Assert.assertFalse("asdf".matches(_string.getPattern()));
	}
	@Test
	public void symbolPattern() {
		SchemeSymbol _symbol = new SchemeSymbol("test");
		Assert.assertTrue(_symbol.getValue().matches(_symbol.getPattern()));
		Assert.assertTrue("$abc".matches(_symbol.getPattern()));
		Assert.assertTrue("_abc".matches(_symbol.getPattern()));
		Assert.assertTrue("-abc".matches(_symbol.getPattern()));
		Assert.assertFalse("\"asdf\"".matches(_symbol.getPattern()));
	}
}
