package com.premit.demo.deserialization;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

import com.premit.demo.serialization.TransLog;

public class DemoDeserialization {
	public static void main(String[] args) {
		try {
			
			FileInputStream fis = new FileInputStream("C:\\Images\\Pics\\Obj.txt");
			
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			//Deserialization
			TransLog transLog =  (TransLog)ois.readObject();
		
			System.out.println("==TransLog==");
			System.out.println(transLog.getHomeAccNo());
			System.out.println(transLog.getBenefieciaryAccNo());
			System.out.println(transLog.getAmount());
			
			fis.close();
			ois.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
