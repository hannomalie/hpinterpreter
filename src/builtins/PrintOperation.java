package builtins;

import java.util.ArrayList;
import java.util.List;

import datatypes.Environment;
import datatypes.SchemeEvaluator;
import datatypes.SchemeExpression;
import datatypes.SchemeFloat;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import datatypes.SchemeString;
import datatypes.SchemeSymbol;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class PrintOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public PrintOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			String output = "";
			
			for (SchemeExpression schemeExpression : params) {
				output += evaluator.evaluate(schemeExpression, env).getValue() + " ";
			}
			
			
			System.out.println("PrintOperation: " + output.trim());

			return params;
		}

}
