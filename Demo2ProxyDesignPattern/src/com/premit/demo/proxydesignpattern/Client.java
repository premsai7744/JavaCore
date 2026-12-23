package com.premit.demo.proxydesignpattern;

public class Client {
	public static void main(String[] args) {
		Locker locker = new ProxyLocker("1234");
		locker.openLocker();
	}
}
