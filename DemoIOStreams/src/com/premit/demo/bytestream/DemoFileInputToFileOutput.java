package com.premit.demo.bytestream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class DemoFileInputToFileOutput {
	
	public static void main(String[] args) {
	
		File f1 = new File("C:\\Images\\Pics\\img.jpg");
		
		try {
			if(f1.exists()) {
				FileInputStream fis = new FileInputStream(f1);
				
				File f2 = new File("C:\\Images\\Pics\\image.jpg");
				
				FileOutputStream fos = new FileOutputStream(f2);
			
				int k = 0;
				while((k=fis.read())!=-1) {
					System.out.println("Reading data from file : "+k);
					fos.write(k);
					System.out.println("Writing data to file : "+k);
				}
				System.out.println("File stored successfully..");
				fis.close();
				fos.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
