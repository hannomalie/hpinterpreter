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
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class IfOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public IfOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {

			
			if (params.size() != 3) {
				throw new InvalidParameterCountException();
			}
			
			if (params.get(0) instanceof SchemeList) {
				SchemeExpression evaluatedParam = evaluator.evaluate(params.get(0), env);
				if (evaluatedParam.equals(SchemeExpression.TRUE())) {
					return evaluator.evaluate(params.get(1), env);
				} else {
					return evaluator.evaluate(params.get(2), env);
				}
			}
			throw new InvalidDataTypeException();
		}

}
