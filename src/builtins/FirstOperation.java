package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class FirstOperation extends BuiltInOperation {
		
		public FirstOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {

			if (params.size() != 1) {
				throw new InvalidParameterCountException("first/head/car", 1, params.size());
			}
			
			if (params.get(0) instanceof SchemeList) {
				SchemeExpression evaluatedParam = su.evaluator.evaluate(params.get(0), env);
				return ((SchemeList) evaluatedParam).first();
			}
			throw new InvalidDataTypeException("first", "list", params.get(0).getClass().getName());
		}

}
