package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.PatternSyntaxException;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

import datatypes.SchemeExpression;
import datatypes.SchemeList;
import exceptions.SyntaxErrorException;


public class SchemeParser {

	public static String EXPRESSIONSTART = "(";
	public static String EXPRESSIONEND = ")";

	public char[] charToNextToken = {' ', ')', '('};
	public char[] charBrackets = {')', '('};

	private List<String> tokens;
	private List<Integer> lineNumbers;
	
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
		
			List<List> twoLists = tokenize(input);
			//this.tokens = tokenize(input);
			this.tokens = twoLists.get(0);
			this.lineNumbers = twoLists.get(1);
	
			//parse(tokens, false, result);
			parse(tokens, lineNumbers, false, result);

			return  (SchemeList) result.getList().get(0);
		} catch (SyntaxErrorException e) {
			return new SchemeList().TRUE();
		}
	}
	
	
	private SchemeList parse(final List<String> tokens, final List<Integer> lineNumbers, boolean inner, SchemeList currentList) throws SyntaxErrorException {

        Integer currentLineNumber = lineNumbers.get(0);
        while (tokens.size() > 0) {
            String current = tokens.get(0);
            tokens.remove(0);
            lineNumbers.remove(0);
            
            if ("(".equals(current)) {
            	
                currentList.add(parse(tokens, lineNumbers, true, new SchemeList()));
                
            } else if (")".equals(current)) {

            	if( inner) {
            		
            		return currentList;
            		
            	} else {
            		
                    throw new SyntaxErrorException("Unmatched close parent", currentLineNumber);
            	}
            	
            } else {
            	
            	currentList.add(new SchemeExpression(current, currentLineNumber));
            }
        }
        
        if (inner) {
            throw new SyntaxErrorException("Unmatched open parent", currentLineNumber);
        } else {

            return currentList;
        }
	}
	
	//public List<String> tokenize(String input) {
	public List<List> tokenize(String input) {
				
		List<List> tokenListLineNumberList = new ArrayList<>();
		String current = "";
		int currentLine = 0;
		List<String> tokens = new ArrayList<>();
		List<Integer> lineNumbers = new ArrayList<>();
		
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			
			if (c == ' ') {
				
				if (current.length() > 0) {

					tokens.add(current);
					lineNumbers.add(currentLine);
					current = "";
					
				}
				
			} else if ('(' == c || ')' == c) {
				
				if(current.length() > 0) {
					tokens.add(current);
					lineNumbers.add(currentLine);
					current = "";
				}
				tokens.add(String.valueOf(c));
				lineNumbers.add(currentLine);
				
			} else if (';' == c && i < input.length()) {
				while (i < input.length() && c != '\n' && c != '\r') {

					i++;
					c = input.charAt(i);
					
				}
				currentLine += 1;
				
			} else if ('\r' == c) {
				if (current.length() > 0) {

					tokens.add(current);
					lineNumbers.add(currentLine);
					current = "";
					
				}
				currentLine += 1;
				
			} else if ('\n' == c) {
				if (current.length() > 0) {

					tokens.add(current);
					lineNumbers.add(currentLine);
					current = "";
					
				}
				
			} else {
				
				current = current + String.valueOf(c);
				
			}
		}
		
		if (current.length() > 0) {
			tokens.add(current);
			lineNumbers.add(currentLine);
		}

		tokenListLineNumberList.add(tokens);
		tokenListLineNumberList.add(lineNumbers);
		//return tokens;
		return tokenListLineNumberList;
	}
	
	public boolean checkParanthesis(String input) throws SyntaxErrorException {
		boolean check = startsAndEndsWithParanthesis(input);
//		boolean check = true;
		if (!check) {
			throw new SyntaxErrorException("expression is not starting and ending with paranthesis: " + input, new Integer(0));
		}
		
		check = paranthesIsBalanced(input);
		if (!check) {
			throw new SyntaxErrorException("unequal count of brackets in: " + input, new Integer(0));
		}
		
		return check;
	}
	
	private boolean startsAndEndsWithParanthesis(String input) {
		String tempInput = input.replaceAll("[\\r]", "");
		tempInput = tempInput.replaceAll("[\\n]", "");
		return (tempInput.startsWith(EXPRESSIONSTART) && tempInput.endsWith(EXPRESSIONEND));
	}
	
	private boolean paranthesIsBalanced (String input) throws SyntaxErrorException {
		try {
			int countStart = countOccurrences(input, '(');
			int countEnd = countOccurrences(input, ')');
			if (countStart != countEnd) {
				return (countStart == countEnd);
			}
		} catch (PatternSyntaxException e) {
			throw new SyntaxErrorException(input, new Integer(0));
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


	public BracketResult findCorrespondingBracket(String input){
		BracketResult res = findCorrespondingBracket(input, 0);
		if (res.first >= 0 && res.second >= 0) {
			return res;
		}
		return new BracketResult(0, 0);
	}
	
	public BracketResult findCorrespondingBracket(String input, int startPos){
		
		int cursor = startPos;
		if (cursor == input.length()) {
			cursor--;
		}
		
		char currentToken = input.charAt(cursor);
		
		if (currentToken == ')') {
			return new BracketResult(cursor, helperFindCorrespondingBracket(input, cursor, '(', true));
			
		} else if (currentToken == '(') {
			return new BracketResult(cursor, helperFindCorrespondingBracket(input, cursor, ')', false));
		} else {
			if (cursor >= 0) {
				cursor--;
				currentToken = input.charAt(cursor);
				if (currentToken == ')') {
					return new BracketResult(cursor, helperFindCorrespondingBracket(input, cursor, '(', true));
					
				} else if (currentToken == '(') {
					return new BracketResult(cursor, helperFindCorrespondingBracket(input, cursor, ')', false));
					
				}
			}
		}

		return null;
	}
	
	private int helperFindCorrespondingBracket(String input, int startPos, char toSearch, boolean backwards) {
		int openBracketCounter = 0;
		int closeBracketCounter = 0;
		int result = -1;

		if (backwards) {
			int cursor = startPos;
			while(cursor >= 0) {
				char current = input.charAt(cursor);
				if ('(' == current) {
					openBracketCounter++;
				} else if (')' == current) {
					closeBracketCounter++;
				}
				if (toSearch == current && closeBracketCounter == openBracketCounter) {
					return cursor;
				}
				cursor--;
			}
		} else {
			int cursor = startPos;
			while(cursor < input.length()) {
				char current = input.charAt(cursor);
				if ('(' == current) {
					openBracketCounter++;
				} else if (')' == current) {
					closeBracketCounter++;
				}
				if (toSearch == current && closeBracketCounter == openBracketCounter) {
					return cursor;
				}
				cursor++;
			}
		}
		return -1;
	}
	

}
