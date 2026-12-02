package com.premit.demo.characterstream;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;

public class DemoConsoleInputToFileOutput {
	public static void main(String[] args) {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
			File f = new File("C:\\Images\\Pics\\Text.txt");
			
			FileWriter fw = new FileWriter(f);
			
			System.out.println("Enter stream data : '@' at the end");
			char ch;
			while((ch = (char)br.read())!='@') {
				fw.write(ch);
			}
			fw.close();
			System.out.println("Data stored into file successfully..");
			
			System.out.println("==Display data from file==");
			FileReader fr = new FileReader(f);
			int k = 0;
			while((k=fr.read())!=-1) {
				System.out.print((char)k);
			}
			fr.close();
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
