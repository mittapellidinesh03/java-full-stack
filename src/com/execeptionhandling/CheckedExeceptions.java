package com.execeptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CheckedExeceptions {

	public static void main(String[] args) throws IOException, InterruptedException, AkhilException {
		File f = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\HtmlCode\\hello.xsl");// if file path is
																									// not there then
																									// IOException
																									// occurs
//		boolean flag=f.createNewFile();  // IOEXception 
		FileReader fr = new FileReader(f);
		fr.read();
		f.canWrite();
		Thread.sleep(1000);// inturrupted Exceptions

		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		if (a > 18) {
			System.out.println("Congratulations Your Eligible For Vote");
		} else {
			throw new AkhilException("Babu Chitti neeku inka Time undhi ra");// Custom Exception
		}
		System.out.println("HELLO GUYS");
//		if(flag) {
//			System.out.println("File created Succussfully");
//		} else {
//			System.out.println("something went wrong");
//		}
	}

}
