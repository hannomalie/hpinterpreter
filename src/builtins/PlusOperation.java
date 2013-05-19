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

public class PlusOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public PlusOperation(SchemeEvaluator evaluator) {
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
				int result = 0;
				for (SchemeExpression e : paramsEvaluated) {
					result += Integer.parseInt(e.getValue());
				}
				return new SchemeInt(String.valueOf(result));
			} else if (SchemeFloat.class.equals(c)) {
				float result = 0;
				for (SchemeExpression e : paramsEvaluated) {
					result += Float.parseFloat(e.getValue());
				}
				return new SchemeFloat(String.valueOf(result));
			} else if (SchemeString.class.equals(c)) {
				String result = "";
				for (SchemeExpression e : paramsEvaluated) {
					result += e.getValue().replaceAll("\"", "");
				}
				return new SchemeString(String.valueOf(result));
			}
			throw new InvalidDataTypeException();
		}

}
