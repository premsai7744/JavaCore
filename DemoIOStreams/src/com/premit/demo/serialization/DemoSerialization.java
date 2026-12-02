package com.premit.demo.serialization;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class DemoSerialization {
	public static void main(String[] args) {
		try {
			TransLog ob = new TransLog(8888,7777,1000);
			
			FileOutputStream fos = new FileOutputStream("C:\\Images\\Pics\\Obj.txt");
			
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			
			//Serialization
			oos.writeObject(ob);
			
			System.out.println("Object stored successfully.");
			
			fos.close();
			oos.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
