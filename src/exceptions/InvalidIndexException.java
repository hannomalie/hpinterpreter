package exceptions;

public class InvalidIndexException extends InvalidParameterCountException {

	public InvalidIndexException(String subject, Integer lineNumber, int expected, int given) {
		super(subject, lineNumber, expected, given);
	}
	
	@Override
	public String getMessage() {
		return "LINE " +lineNumber+1 + ": " + "Invalid index access on " + subject + ": tried to access index " + this.expected + " but only " + given + " given.";
	}

}
