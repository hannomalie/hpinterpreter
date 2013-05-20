package exceptions;

public class InvalidIndexException extends InvalidParameterCountException {

	public InvalidIndexException(String subject, int expected, int given) {
		super(subject, expected, given);
	}
	
	@Override
	public String getMessage() {
		return "Invalid index access on " + subject + ": tried to access index " + this.expected + " but only " + given + " given.";
	}

}
