package com.premit.demo;

import java.util.Optional;

public class Converter {
	public static Optional<String> convertToUpperCase(String value) {
		return Optional.of(value.toUpperCase());
	}
}
