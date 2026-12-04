package com.execeptionhandling;

import java.io.File;
import java.io.IOException;

public class FileIo2 {

	public static void main(String[] args) throws IOException {
		File f = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\js\\hello.txt");
		System.out.println(f.getAbsolutePath());
		System.out.println(f.getCanonicalPath());
		System.out.println(f.getAbsoluteFile());
		System.out.println(f.getCanonicalFile());

		System.out.println(f.getFreeSpace());
		System.out.println(f.getUsableSpace());
		System.out.println(f.getTotalSpace());

		if (!f.exists()) {
			f.createNewFile();
		} else {
			System.out.println("same file already existed");
		}
	}

}
