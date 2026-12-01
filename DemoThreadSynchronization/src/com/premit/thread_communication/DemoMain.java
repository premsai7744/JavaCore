package com.premit.thread_communication;

public class DemoMain {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer();
		
		Producer p = new Producer(sb);
		Consumer c = new Consumer(p);
		
		Thread t1 = new Thread(p);
		Thread t2 = new Thread(c);
		
		t2.setPriority(Thread.MAX_PRIORITY);
		t1.setPriority(Thread.MIN_PRIORITY);
		
		t2.start();
		t1.start();
	

	}
}
