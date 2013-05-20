package builtins;

import main.SchemeEvaluator;
import datatypes.Environment;
import datatypes.SchemeExpression;
import datatypes.SchemeList;
import datatypes.SchemeProcedure;
import datatypes.SchemeSymbol;
import exceptions.InvalidDataTypeException;
import exceptions.InvalidParameterCountException;
import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class DefineOperation extends BuiltInOperation {
		
		
		public DefineOperation() {
		}
	
		@Override
		public SchemeExpression process(SchemeList params, Environment env) throws SymbolNotDefinedException, InvalidParameterCountException {
			
			if (params.size() != 2) {
				throw new InvalidParameterCountException("define", 2, params.size());
			}
			
			if (params.size() == 2 && params.get(0).getValue().matches(SchemeEvaluator._symbol)) {
				SchemeSymbol name = new SchemeSymbol(params.get(0).getValue());
				SchemeExpression definition = params.get(1);
				try {
					env.define(name.getValue(), su.evaluate(definition, env));
				} catch (ReservedKeyWordException e) {
					e.printStackTrace();
				} catch (SymbolAlreadeDefinedException e) {
					e.printStackTrace();
				}

				return SchemeExpression.NIL();
				
			} else if (params.size() == 2 && params.get(0) instanceof SchemeList && params.get(1) instanceof SchemeList) {
				SchemeList definition = (SchemeList) params.get(0);
				String name = definition.get(0).getValue();
				SchemeList lambdaParameters = definition.rest();
				SchemeList lambdaBody = (SchemeList) params.get(1);
				SchemeProcedure lambda = new SchemeProcedure(lambdaParameters, lambdaBody, new Environment(env));
				try {
					env.define(name, lambda);
				} catch (ReservedKeyWordException | SymbolAlreadeDefinedException e) {
					e.printStackTrace();
				}
				return SchemeExpression.NIL();
			}
			throw new InvalidDataTypeException("define", "symbol, list", params.get(0).getClass().getName());
		}

}
