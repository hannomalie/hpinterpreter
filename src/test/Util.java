package test;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import datatypes.SchemeParser;

public class Util {
	SchemeParser parser = new SchemeParser();
	
	@Test
	public void tokenize() {
		List<String> tokens = parser.tokenize("(axc , b)");
		List<String> splitted = new ArrayList();
		splitted.add("(");
		splitted.add("axc");
		splitted.add(",");
		splitted.add("b");
		splitted.add(")");
		for (int i = 0; i < tokens.size(); i++) {
			Assert.assertEquals(splitted.get(i), tokens.get(i));
		}
	}

}
