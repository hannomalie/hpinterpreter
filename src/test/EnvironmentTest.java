package test;

import junit.framework.Assert;

import org.junit.Test;

import datatypes.Environment;
import datatypes.SchemeExpression;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class EnvironmentTest {

	@Test
	public void simpleEnvironment() throws SymbolAlreadeDefinedException, ReservedKeyWordException {
		Environment env = new Environment();
		env.define("test", new SchemeExpression());
		env.define("test2", new SchemeExpression());
		System.out.println(env);
		Assert.assertTrue(env.contains("test"));
	}
	@Test
	public void nestedEnvironment() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		Environment testEnv = new Environment(parentEnv);
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		Assert.assertTrue(testEnv.contains("test"));
		Assert.assertNotSame(null, testEnv.lookup("test"));
		Assert.assertEquals(ex, testEnv.lookup("test"));
	}
	@Test(expected=SymbolAlreadeDefinedException.class)
	public void alreadyDefined() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.define("test", ex);
	}
	@Test(expected=SymbolNotDefinedException.class)
	public void notDefined() throws SymbolAlreadeDefinedException, ReservedKeyWordException, SymbolNotDefinedException {
		Environment parentEnv = new Environment();
		SchemeExpression ex = new SchemeExpression();
		parentEnv.define("test", ex);
		parentEnv.lookup("testxxx");
	}
}
