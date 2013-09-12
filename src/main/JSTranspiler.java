package main;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import datatypes.ParsedList;
import datatypes.SchemeExpression;
import datatypes.SchemeFloat;
import datatypes.SchemeInt;
import datatypes.SchemeList;
import datatypes.SchemeQuote;
import datatypes.SchemeString;
import datatypes.SchemeSymbol;
import datatypes.SchemeVoid;
import exceptions.InvalidParameterCountException;

public class JSTranspiler {

	public static String _float = new SchemeFloat().getPattern();
	public static String _int = new SchemeInt().getPattern();
	public static String _symbol = new SchemeSymbol().getPattern();
	public static String _string = new SchemeString().getPattern();
	
	public String transpile(SchemeExpression ex) throws InvalidParameterCountException {
		
		String token = ex.getValue();
		
		if (ex instanceof ParsedList && !(ex instanceof SchemeList)) {

			ParsedList first = ((ParsedList) ex).first();
			String firstTokens = "";
			try {
				firstTokens = first.getList().get(0).getValue();
			} catch (Exception e) {
				return "";
			}
			ParsedList rest = ((ParsedList) ex).rest();
			List<String> transpiledRest = new ArrayList();
			
			for (SchemeExpression schemeExpression : rest) {
				transpiledRest.add(transpile(schemeExpression));
			}
			
			if (firstTokens.startsWith("+")) {
				return StringUtils.join(transpiledRest, "+");
				
			} else if (firstTokens.startsWith("-")) {
				return StringUtils.join(transpiledRest, "-");
				
			} else if (firstTokens.startsWith("*")) {
				return StringUtils.join(transpiledRest, "*");
				
			} else if (firstTokens.startsWith("/")) {
				return StringUtils.join(transpiledRest, "/");
				
			} else if (firstTokens.startsWith("<=")) {
				return "(" + transpiledRest.get(0) + "<=" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith(">=")) {
				return "(" + transpiledRest.get(0) + ">=" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith("<")) {
				return "(" + transpiledRest.get(0) + "<" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith(">")) {
				return "(" + transpiledRest.get(0) + ">" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith("!=")) {
				return "(" + transpiledRest.get(0) + "!=" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith("=") || firstTokens.startsWith("equal")) {
				return "(" + transpiledRest.get(0) + "==" + transpiledRest.get(1) + ")";
				
			}  else if (firstTokens.startsWith("eq?")) {
				return "(" + transpiledRest.get(0) + "===" + transpiledRest.get(1) + ")";
				
			} else if (firstTokens.startsWith("max")) {
				return "Math.max(" + StringUtils.join(transpiledRest, ",") + ")";
				
			} else if (firstTokens.startsWith("min")) {
				return "Math.min(" + StringUtils.join(transpiledRest, ",") + ")";
				
			} else if (firstTokens.startsWith("list")) {
				return "(" + StringUtils.join(transpiledRest, ",") + ")";
				
			} else if (firstTokens.startsWith("begin")) {
				return "begin";
				
			} else if (firstTokens.startsWith("nil")) {
				return "null";
				
			} else if (firstTokens.startsWith("cons")) {
				return "(" + StringUtils.join(transpiledRest, ",") + ")";
				
			} else if (firstTokens.startsWith("first") || firstTokens.startsWith("head") || firstTokens.startsWith("car")) {
				return "[" + StringUtils.join(transpiledRest, ",") + "].first()";
				
			} else if (firstTokens.startsWith("transpiledRest") || firstTokens.startsWith("tail") || firstTokens.startsWith("cdr")) {
				return "[" + StringUtils.join(transpiledRest, ",") + "].rest()";
				
			} else if (firstTokens.startsWith("length")) {
				return "[" + StringUtils.join(transpiledRest, ",") + "].length()";
				
			} else if (firstTokens.startsWith("if")) {
				return "";
				
			} else if (firstTokens.startsWith("and")) {
				return "";
				
			} else if (firstTokens.startsWith("or")) {
				return "";
				
			} else if (firstTokens.startsWith("define")) {
				return transpiledRest.get(0) + "=" + transpiledRest.get(1) + ";";
				
			} else if (firstTokens.startsWith("print")) {
				return "";
				
			} else if (firstTokens.startsWith("set!")) {
				return "";
				
			} else if (firstTokens.startsWith("lambda")) {
				return "";
				
			} else if (firstTokens.startsWith("let")) {
				if (transpiledRest.size() != 3) {
				} else {
					
					return "";
				}
				
			} else if (firstTokens.startsWith("quote")) {
				return "";
				
			} else if (firstTokens == "void") {
				return "";
			} else if (firstTokens.matches(_symbol)) {
				return "";
			} else if (firstTokens.matches(_float)) {
				return "";
			} else if (firstTokens.matches(_int)) {
				return "";
			}  else {
				return "";
			}
			
		} else if (token.matches(_float)) {
			return token;
		} else if (token.matches(_int)) {
			return token;
		}  else if (token.startsWith("nil")) {
			return "null";
		}	
			else if (token.matches(_string)) {
				return token;
		} else if (ex instanceof SchemeVoid || token == "void") {
			return token;
		} else if (token.matches(_symbol)) {
			return token;
		} else if (ex instanceof SchemeQuote) {
			return token;
		}
		return token;
	}
}
