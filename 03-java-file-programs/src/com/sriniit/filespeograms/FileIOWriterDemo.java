package com.sriniit.filespeograms;

import java.io.FileWriter;
import java.io.IOException;

public class FileIOWriterDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileWriter writer=new FileWriter("hello.txt");
		
		writer.write("hi ");
		writer.write("hello ");
		writer.write("how are you..!");
		
		writer.flush();
		
		writer.close();
		
		

	}

}
