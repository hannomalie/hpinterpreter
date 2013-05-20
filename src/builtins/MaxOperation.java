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

public class MaxOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public MaxOperation(SchemeEvaluator evaluator) {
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
				int max = Integer.MIN_VALUE;
				for (SchemeExpression e : paramsEvaluated) {
					if(Integer.parseInt(e.getValue()) > max) {
						max = Integer.parseInt(e.getValue());
					}
				}
				return new SchemeInt(String.valueOf(max));
			} else if (SchemeFloat.class.equals(c)) {
				float max = Float.MIN_NORMAL;
				for (SchemeExpression e : paramsEvaluated) {
					if(Float.parseFloat(e.getValue()) > max) {
						max = Float.parseFloat(e.getValue());
					}
				}
				return new SchemeFloat(String.valueOf(max));
			}
			throw new InvalidDataTypeException();
		}

}
