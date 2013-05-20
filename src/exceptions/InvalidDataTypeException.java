package exceptions;

public class InvalidDataTypeException extends RuntimeException {
	
	String subject;
	String expected;
	String given;
	
	public InvalidDataTypeException(String subject, String expectedCommaSeperated, String given) {
		this.subject = subject;
		this.expected = expectedCommaSeperated;
		this.given = given;
	}
	
	@Override
	public String getMessage() {
		return subject + " expected " + expected + " instead of " + given;
	}
	
}
