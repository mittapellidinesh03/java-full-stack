package com.execeptionhandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileIo4 {
	public static void main(String[] args) throws IOException, FileNotFoundException {
		File f1 = new File("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\css\\html\\hello1.txt");
		// f1.createNewFile();
		FileReader fr = new FileReader(f1);
		FileWriter fw = new FileWriter(f1);
		BufferedWriter bw = new BufferedWriter(fw);
		bw.write(40);
		bw.newLine();
		bw.write('A');
		bw.newLine();
		bw.write('B');
		bw.flush();
		PrintWriter pw = new PrintWriter("C:\\Users\\Dinesh\\OneDrive\\Desktop\\HtmlBasics\\css\\html\\hello2.txt");
		pw.println("Hello Friends Have a Nice Day");
		pw.println("Hello Friends Have a Nice Day");
		pw.println("Hello Friends Have a Nice Day");
		pw.flush();
		fw.write('A');
		fw.write('\n');
		fw.write(65);
		fw.write('\n');
		fw.write("java is simple");
		fw.flush();
		try (BufferedReader br = new BufferedReader(fr)) {
			String line = br.readLine();
			while (line != null) {
				System.out.println(line);
				line = br.readLine();
			}
		}
	}
}
