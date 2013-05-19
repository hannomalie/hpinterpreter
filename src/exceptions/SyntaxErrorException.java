package exceptions;

public class SyntaxErrorException extends Throwable  {

	public SyntaxErrorException(String input) {
		System.err.println("SyntaxErrorException because of " + input);
	}

}
