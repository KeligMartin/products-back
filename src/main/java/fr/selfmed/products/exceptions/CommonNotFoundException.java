package fr.selfmed.products.exceptions;

public class CommonNotFoundException extends RuntimeException{
	public CommonNotFoundException() {
		super();
	}

    public CommonNotFoundException(String message) {
      super(message);
    }

    public CommonNotFoundException(String message, Throwable cause) {
      super(message, cause);
    }
}
