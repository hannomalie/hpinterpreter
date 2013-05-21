package exceptions;

public class InvalidParameterCountException extends Throwable {
	
	protected String subject;
	protected int expected;
	protected int given;
	Integer lineNumber;

	public InvalidParameterCountException(String subject, Integer lineNumber, int expected, int given) {
		this.subject = subject;
		this.expected = expected;
		this.given = given;
		this.lineNumber = lineNumber;
	}

	@Override
	public String getMessage() {
		return "LINE " +lineNumber+1 + ": " + subject + " expected " + expected + " parameters, but " + given + " is/are given";
	}
}
