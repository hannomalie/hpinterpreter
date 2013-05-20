package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class RestOperation extends BuiltInOperation {
		
		public RestOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {

			
			if (params.size() != 1) {
				throw new InvalidParameterCountException("rest/tail/cdr", 2, params.size());
			}
			
			if (params.get(0) instanceof SchemeList) {
				SchemeExpression evaluatedParam = su.evaluator.evaluate(params.get(0), env);
				return ((SchemeList) evaluatedParam).rest();
			}
			throw new InvalidDataTypeException("rest", "list", params.get(0).getClass().getName());
		}

}
