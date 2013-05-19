package datatypes;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

import exceptions.SyntaxErrorException;


public class SchemeParser {

	public static String EXPRESSIONSTART = "(";
	public static String EXPRESSIONEND = ")";

	public char[] charToNextToken = {' ', ')', '('};
	public char[] charBrackets = {')', '('};
	
	private List<String> tokens;
	
	public SchemeParser() {
		
	}
	
	public String removeFirstOuterBrackets (String input) {
		int firstOpenBracketIndex = input.indexOf(EXPRESSIONSTART);
		int lastCloseBracketIndex = input.lastIndexOf(EXPRESSIONEND);
		if (firstOpenBracketIndex >= 0) {
			return input.substring(firstOpenBracketIndex+1, lastCloseBracketIndex);	
		} else {
			return input;
		}
	}

	public SchemeList parseAll(String input) {

		SchemeList result = new SchemeList();
		try {
			checkParanthesis(input);
		
		
			this.tokens = tokenize(input);
	
			parse(tokens, false, result);

			return  (SchemeList) result.getList().get(0);
		} catch (SyntaxErrorException e) {
			System.err.println(e);
			return new SchemeList();
		}
	}
	
	
	private SchemeList parse(final List<String> tokens, boolean inner, SchemeList currentList) throws SyntaxErrorException {

		
        while (tokens.size() > 0) {
            String current = tokens.get(0);
            tokens.remove(0);
            
            if ("(".equals(current)) {
            	
                currentList.add(parse(tokens, true, new SchemeList()));
                
            } else if (")".equals(current)) {

            	if( inner) {
            		
            		return currentList;
            		
            	} else {
            		
                    throw new SyntaxErrorException("Unmatched close parent");
            	}
            	
            } else {
            	
            	currentList.add(new SchemeExpression(current));
            }
        }
        
        if (inner) {
            throw new SyntaxErrorException("Unmatched open parent");
        } else {

            return currentList;
        }
	}
	
	public List<String> tokenize(String input) {
		
		String current = "";
		List<String> tokens = new ArrayList<>();
		
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			
			if (c == ' ') {
				
				if (current.length() > 0) {
					
					tokens.add(current);
					current = "";
					
				}
				
			} else if ('(' == c || ')' == c) {
				
				if(current.length() > 0) {
					tokens.add(current);
					current = "";
				}
				tokens.add(String.valueOf(c));
				
			} else {
				
				current = current + String.valueOf(c);
				
			}
		}
		
		if (current.length() > 0) {
			tokens.add(current);
		}
		    
		return tokens;
		
	}
	
	public void checkParanthesis(String input) throws SyntaxErrorException {
		boolean check = startsAndEndsWithParanthesis(input);
		if (!check) {
			throw new SyntaxErrorException("expression is not starting and ending with paranthesis: " + input);
		}
		
		check = paranthesIsBalanced(input);
		if (!check) {
			throw new SyntaxErrorException("unequal count of brackets in: " + input);
		}
	}
	
	private boolean startsAndEndsWithParanthesis(String input) {
		return (input.startsWith(EXPRESSIONSTART) && input.endsWith(EXPRESSIONEND));
	}
	
	private boolean paranthesIsBalanced (String input) throws SyntaxErrorException {
		try {
			int countStart = countOccurrences(input, '(');
			int countEnd = countOccurrences(input, ')');
			if (countStart != countEnd) {
				return (countStart == countEnd);
			}
		} catch (PatternSyntaxException e) {
			throw new SyntaxErrorException(input);
		}
		return true;
	}
	
	public int findNextOccurence(String haystack, char[] needles) {
		Character[] a = convert(needles);
		Integer[] b = new Integer[needles.length];
		
		for (int i = 0; i < needles.length; i++) {
			b[i] = haystack.indexOf(String.valueOf(needles[i]));
		}
		int lowest = Collections.max(Arrays.asList(b));
		
		for (int i = 0; i < b.length; i++) {
			if (b[i] < lowest && b[i] >= 0) {
				lowest = b[i];
			}
		}
		
		return lowest;
	}
	
	public int findNextOccurence(String haystack, char needle) {
		int pos = haystack.indexOf(String.valueOf(needle));
		
		if (pos <0) {
			return 0;
		}
		
		return pos;
	}
	
	public int countOccurrences(String haystack, char needle)
	{
	    int count = 0;
	    for (int i=0; i < haystack.length(); i++)
	    {
	        if (haystack.charAt(i) == needle)
	        {
	             count++;
	        }
	    }
	    return count;
	}
	
	public Character[] convert(char[] chars) {
        Character[] copy = new Character[chars.length];
        for(int i = 0; i < copy.length; i++) {
            copy[i] = Character.valueOf(chars[i]);
        }
        return copy;
    }

	public JTree convert(SchemeList input) {
		
		DefaultMutableTreeNode root = new DefaultMutableTreeNode("Root");
		addAllChildren(input, root);
		
		JTree tree = new JTree(root);
		return tree;
		
	}
	
	private void addAllChildren(SchemeList list, DefaultMutableTreeNode target) {
		for (int i = 0; i < list.getList().size(); i++) {
			SchemeExpression ex = list.getList().get(i);
			target.add(ex);
			if (ex instanceof SchemeList) {
				addAllChildren(((SchemeList) ex), ex);
			}
		}
	}
}
