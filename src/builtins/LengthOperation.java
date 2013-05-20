package builtins;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class LengthOperation extends BuiltInOperation {
		
		public LengthOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {

			
			if (params.size() != 1) {
				throw new InvalidParameterCountException("length", 1, params.size());
			}
			
			if (params.get(0) instanceof SchemeList) {
				SchemeExpression evaluatedParam = su.evaluator.evaluate(params.get(0), env);
				return new SchemeInt(String.valueOf(((SchemeList) evaluatedParam).size()));
			}
			throw new InvalidDataTypeException("length", "list", params.get(0).getClass().getName());
		}

}
