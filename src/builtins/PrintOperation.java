package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class PrintOperation extends BuiltInOperation {
		
		public PrintOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			String output = "";
			
			for (SchemeExpression schemeExpression : params) {
				output += su.evaluator.evaluate(schemeExpression, env).getValue() + " ";
			}
			
			
			System.out.println("PrintOperation: " + output.trim());

			return params;
		}

}
