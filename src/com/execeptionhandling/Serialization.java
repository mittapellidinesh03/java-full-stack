package com.execeptionhandling;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Test implements Serializable {
	public static final long serialVersionUID = 1L;
	String username = "Sanjay";
	transient String password = "Sanjay123";

}

public class Serialization {
	public static void main(String[] args) throws IOException {

		System.out.println("main method started");
		Test t = new Test();
		File f = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\css\\html\\hello3.txt");
		FileOutputStream fos = new FileOutputStream(f);
		try (ObjectOutputStream oos = new ObjectOutputStream(fos)) {
			oos.writeObject(t);
		} catch (IOException i) {
			System.out.println(i.getMessage());
		}
		System.out.println("Main method Ended");
	}
}
