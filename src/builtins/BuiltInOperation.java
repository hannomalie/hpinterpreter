package builtins;

import java.util.List;

import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.SymbolNotDefinedException;

public abstract class BuiltInOperation {
	
	public abstract SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException;
	
	protected Class haveAllCommonDataType(List<SchemeExpression> results) {
		Class c = results.get(0).getClass();
		
		for (SchemeExpression schemeExpression : results) {
			if (!c.isInstance(schemeExpression)) {
				throw new InvalidDataTypeException();
			}
		}
		
		return c;
	}

}
