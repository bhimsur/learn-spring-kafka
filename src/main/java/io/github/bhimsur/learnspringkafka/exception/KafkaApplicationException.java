package io.github.bhimsur.learnspringkafka.exception;

public class KafkaApplicationException extends RuntimeException {
	private final String message;

	public KafkaApplicationException(String message) {
		super(message);
		this.message = message;
	}

	@Override
	public String getMessage() {
		return message;
	}
}