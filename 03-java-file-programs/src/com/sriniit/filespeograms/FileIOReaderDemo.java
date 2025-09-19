package com.sriniit.filespeograms;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileIOReaderDemo {

	public static void main(String[] args) throws IOException  {
		// TODO Auto-generated method stub
		
		FileReader fr=new FileReader("hello.txt");		
		BufferedReader br= new BufferedReader(fr);
		
		String line=br.readLine();
		
		while(line!=null) {
			System.out.print(line);
			line=br.readLine();
		}
		br.close();

	}

}
