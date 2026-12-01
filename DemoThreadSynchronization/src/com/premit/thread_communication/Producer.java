package com.premit.thread_communication;
	
public class Producer implements Runnable{
	
	public StringBuffer sb = null;
	
	public Producer(StringBuffer sb) {
		this.sb = sb;
	}
	
	@Override
	public void run() {
		synchronized (sb) {
			for(int i=1;i<=10;i++) {
				sb.append(i);
				System.out.println("Producer writing data to buffer..");
				try {
					Thread.sleep(2000);
				}catch(Exception e) {
					e.printStackTrace();
				}
			}
			sb.notify();
		}
	}
}
