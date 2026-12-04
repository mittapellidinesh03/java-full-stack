package com.execeptionhandling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class FileIo3 {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f1 = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\css\\html\\hello.txt");
		f1.mkdir();
		FileReader fr = new FileReader(f1);//instead of this we use bufferedreader
		int i = fr.read();
		while (i != -1) {
			System.out.print((char) i);
			Thread.sleep(100);
			i = fr.read();
		}
//
//		File f2 = new File(f1, "hello.txt");
//		f2.createNewFile();
		System.out.println("=================================================");
		File f = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\HtmlCode");
		String[] names = f.list();
		int count = 0;
		for (String n : names) {
			System.out.println(n);
			count++;
		}
		System.out.println("the Total files of my folder:" + count);
	}

}
