package exceptions;

public class InvalidParameterCountException extends Throwable {
	
	protected String subject;
	protected int expected;
	protected int given;

	public InvalidParameterCountException(String subject, int expected, int given) {
		this.subject = subject;
		this.expected = expected;
		this.given = given;
	}

	@Override
	public String getMessage() {
		return subject + " expected " + expected + " parameters, but " + given + " is/are given";
	}
}
