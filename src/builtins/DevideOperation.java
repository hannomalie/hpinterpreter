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

public class DevideOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public DevideOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			List<SchemeExpression> paramsEvaluated = new ArrayList<>();
			for (SchemeExpression schemeExpression : params) {
				paramsEvaluated.add(evaluator.evaluate(schemeExpression, env));
			}
			
			Class c = haveAllCommonDataType(paramsEvaluated);
			
			if (SchemeInt.class.equals(c)) {
				int result = Integer.parseInt(paramsEvaluated.get(0).getValue());
				for (int i = 1; i < paramsEvaluated.size(); i++) {
					result /= Integer.parseInt(paramsEvaluated.get(i).getValue());
				}
				return new SchemeInt(String.valueOf(result));
			} else if (SchemeFloat.class.equals(c)) {
				float result = Float.parseFloat(paramsEvaluated.get(0).getValue());
				for (int i = 1; i < paramsEvaluated.size(); i++) {
					result /= Float.parseFloat(paramsEvaluated.get(i).getValue());
				}
				return new SchemeFloat(String.valueOf(result));
			}
			throw new InvalidDataTypeException();
		}

}
