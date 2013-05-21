package exceptions;

public class InvalidDataTypeException extends RuntimeException {
	
	String subject;
	String expected;
	String given;
	Integer lineNumber;
	
	public InvalidDataTypeException(String subject, Integer lineNumber, String expectedCommaSeperated, String given) {
		this.subject = subject;
		this.expected = expectedCommaSeperated;
		this.given = given;
		this.lineNumber = lineNumber;
	}

	@Override
	public String getMessage() {
		return "LINE " +lineNumber+1 + ": " + subject + " expected " + expected + " instead of " + given;
	}
	@Override
	public String toString() {
		return "LINE " +lineNumber+1 + ": " + subject + " expected " + expected + " instead of " + given;
	}
	
}
