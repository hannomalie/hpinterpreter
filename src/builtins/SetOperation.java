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
import datatypes.SchemeSymbol;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class SetOperation extends BuiltInOperation {
		
		private SchemeEvaluator evaluator;
		
		public SetOperation(SchemeEvaluator evaluator) {
			this.evaluator = evaluator;
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws InvalidParameterCountException, SymbolNotDefinedException {
			
			if (params.size() != 2) {
				throw new InvalidParameterCountException();
			}
			
			if (params.get(0).getValue().matches(evaluator._symbol)) {
				SchemeSymbol name = new SchemeSymbol(params.get(0).getValue());
				SchemeExpression definition = params.get(1);
				env.update(name.getValue(), definition);

				return SchemeExpression.NIL();
				
			} else if (params.get(0) instanceof SchemeList) {
				
			}
			throw new InvalidDataTypeException();
		}

}
