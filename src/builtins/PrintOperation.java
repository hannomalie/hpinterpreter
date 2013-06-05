package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolException;

public class PrintOperation extends BuiltInOperation {
		
		public PrintOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws InvalidParameterCountException, ReservedKeyWordException {
			String output = "";
			
			try {
				output += su.evaluate(params.get(0), env);
			} catch (SymbolException e) {
				System.err.println(e);
				return params;
			}
			
			System.out.println("PrintOperation: " + output.trim());

			debug("print returns nil");
			return SchemeList.NIL();
		}

}
