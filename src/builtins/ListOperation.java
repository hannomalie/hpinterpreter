package builtins;

import java.util.ArrayList;
import java.util.List;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public class ListOperation extends BuiltInOperation {
		
		public ListOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			List<SchemeExpression> paramsEvaluated = new ArrayList<>();
			for (SchemeExpression schemeExpression : params) {
				paramsEvaluated.add(su.evaluator.evaluate(schemeExpression, env));
			}
			
			haveAllCommonDataType(paramsEvaluated);
			
			SchemeList result = new SchemeList();
			for (SchemeExpression schemeExpression : paramsEvaluated) {
				result.add(schemeExpression);
			}
			return result;
		}

}
