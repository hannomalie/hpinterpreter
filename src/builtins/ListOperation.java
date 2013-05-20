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

public class ListOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public ListOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			List<SchemeExpression> paramsEvaluated = new ArrayList<>();
			for (SchemeExpression schemeExpression : params) {
				paramsEvaluated.add(evaluator.evaluate(schemeExpression, env));
			}
			
			Class c = haveAllCommonDataType(paramsEvaluated);
			
			SchemeList result = new SchemeList();
			for (SchemeExpression schemeExpression : paramsEvaluated) {
				result.add(schemeExpression);
			}
			return result;
		}

}
