package com.execeptionhandling;

import java.io.File;
import java.io.IOException;

public class FileIo {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\js\\hello.txt");
		boolean status = f.createNewFile();
		System.out.println(f.canExecute());
		System.out.println(f.canRead());
		System.out.println(f.canWrite());
		if (status)
			System.out.println("FILE is Created");
		else
			System.out.println("something went wrong");
		f.delete();
	}

}
