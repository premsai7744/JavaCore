package com.premit.mutual_exclusion.synchronizedmethod;

import java.util.Date;

public class Selection {
	public synchronized void select(int n,String name) {
		if(n<=Available.available) {			
			System.out.println("Ticked booked for : "+name+" Time : "+new Date());
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		 	Available.available = Available.available-n;
		} else {
			System.out.println("Ticket not available for : "+name);
		}
	}
}
