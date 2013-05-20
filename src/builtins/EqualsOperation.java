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

public class EqualsOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public EqualsOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			List<SchemeExpression> paramsEvaluated = new ArrayList<>();
			for (SchemeExpression schemeExpression : params) {
				paramsEvaluated.add(evaluator.evaluate(schemeExpression, env));
			}
			
			if (paramsEvaluated.size() != 2) {
				throw new InvalidParameterCountException();
			}
			
			Class c = haveAllCommonDataType(paramsEvaluated);
			
			if (SchemeInt.class.equals(c)) {
				int first = Integer.parseInt(paramsEvaluated.get(0).getValue());
				int second = Integer.parseInt(paramsEvaluated.get(1).getValue());
				
				if (first == second) {
					return SchemeExpression.TRUE();
				}
				return SchemeExpression.FALSE();
			} else if (SchemeFloat.class.equals(c)) {
				float first = Float.parseFloat(paramsEvaluated.get(0).getValue());
				float second = Float.parseFloat(paramsEvaluated.get(1).getValue());
				
				if (first == second) {
					return SchemeExpression.TRUE();
				}
				return SchemeExpression.FALSE();
			} else if (SchemeString.class.equals(c)) {
				String first = paramsEvaluated.get(0).getValue();
				String second = paramsEvaluated.get(1).getValue();
				
				if (first.equals(second)) {
					return SchemeExpression.TRUE();
				}
				return SchemeExpression.FALSE();
			}
			throw new InvalidDataTypeException();
		}

}
