package datatypes;

import java.util.HashMap;
import java.util.Map;

import javax.swing.text.StyledEditorKit.ForegroundAction;
import javax.swing.text.html.HTMLDocument.Iterator;

import exceptions.ReservedKeyWordException;
import exceptions.SymbolAlreadeDefinedException;
import exceptions.SymbolNotDefinedException;

public class Environment {
	
	private Map<String, SchemeExpression> env = new HashMap<>();
	private Environment parent;
	
	public boolean contains(String key) {
		if(env.containsKey(key)) {
			return true;
		} else if (parent != null && parent.env.containsKey(key)) {
			return true;
		}
		
		return false;
	}
	
	public void define(String key, SchemeExpression value) throws ReservedKeyWordException, SymbolAlreadeDefinedException {
		boolean isBuiltIn = false;
		if (isBuiltIn) {
			throw new ReservedKeyWordException();
		} else if (contains(key)) {
			throw new SymbolAlreadeDefinedException();
		} else {
			env.put(key, value);
		}
	}
	
	public void update(String key, SchemeExpression value) throws SymbolNotDefinedException {
		if (env.containsKey(key)) {
			env.put(key, value);
		} else if (parent.contains(key)) {
			parent.update(key, value);
		} else {
			throw new SymbolNotDefinedException();
		}
	}
	
	public SchemeExpression lookup(String key) throws SymbolNotDefinedException {
		SchemeExpression result = null;
		
		if (env.containsKey(key)) {
			result = env.get(key);
		} else if (parent != null && parent.contains(key)) {
			result = parent.lookup(key);
		}
		
		if (null == result) {
			throw new SymbolNotDefinedException();
		} else {
			return result;
		}
	}

	public Environment(Environment parent) {
		this.parent = parent;
		
	}

	public Environment() {
	}

	@Override
	public String toString() {
		String string = "";
		java.util.Iterator<String> it = env.keySet().iterator();
		while(it.hasNext()) {
			String key = it.next();
			string +=  key + "=" + env.get(key) + ", ";
		}
		
		return string.trim();
	}
}
