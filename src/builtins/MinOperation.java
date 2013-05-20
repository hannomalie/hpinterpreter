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

public class MinOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public MinOperation(SchemeEvaluator evaluator) {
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
				int min = Integer.MAX_VALUE;
				for (SchemeExpression e : paramsEvaluated) {
					if(Integer.parseInt(e.getValue()) < min) {
						min = Integer.parseInt(e.getValue());
					}
				}
				return new SchemeInt(String.valueOf(min));
			} else if (SchemeFloat.class.equals(c)) {
				float min = Float.MAX_VALUE;
				for (SchemeExpression e : paramsEvaluated) {
					if(Float.parseFloat(e.getValue()) < min) {
						min = Float.parseFloat(e.getValue());
					}
				}
				return new SchemeFloat(String.valueOf(min));
			}
			throw new InvalidDataTypeException();
		}

}
