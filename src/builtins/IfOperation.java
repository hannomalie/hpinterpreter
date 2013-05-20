package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class IfOperation extends BuiltInOperation {
		
		public IfOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {

			
			if (params.size() != 3) {
				throw new InvalidParameterCountException("if", 3, params.size());
			}
			
			if (params.get(0) instanceof SchemeList) {
				SchemeExpression evaluatedParam = su.evaluator.evaluate(params.get(0), env);
				if (evaluatedParam.equals(SchemeExpression.TRUE())) {
					return su.evaluator.evaluate(params.get(1), env);
				} else {
					return su.evaluator.evaluate(params.get(2), env);
				}
			}
			throw new InvalidDataTypeException("if", "true, false", params.get(0).getClass().getName());
		}

}
