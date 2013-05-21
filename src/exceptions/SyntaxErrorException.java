package exceptions;

public class SyntaxErrorException extends Throwable  {

	public SyntaxErrorException(String input, Integer lineNumber) {
		System.err.println("LINE " +lineNumber+1 + ": " + "SyntaxErrorException because of " + input);
	}
}
