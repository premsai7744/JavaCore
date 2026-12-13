package com.premit.primitivestreams;

public record Order(String item, int quantity, long orderTimestampMs, double unitPrice) {
	
}
