package com.premit.thread_communication;

public class Consumer implements Runnable{
	
	public Producer p = null;
	
	public Consumer(Producer p) {
		this.p = p;
	}
	
	@Override
	public void run() {
		synchronized (p.sb) {
			try {
				System.out.println("Consumer started but blocked on wait.");
				p.sb.wait();
			    System.out.println("==Display using consumer==");
			    System.out.println(p.sb.toString());
			} catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}
