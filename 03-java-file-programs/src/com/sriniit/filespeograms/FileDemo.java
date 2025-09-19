package com.sriniit.filespeograms;

import java.io.File;
import java.io.IOException;

public class FileDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		
		  File f=new
		  File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs\\Hello.txt"
		  ); boolean status=f.createNewFile(); System.out.println(status);
		  
		  File f1=new
		  File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs\\abc.txt"
		  ); boolean status1=f1.createNewFile(); System.out.println(status1);
		  
		  File f2=new File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs\\123.txt");
		  boolean status2=f2.createNewFile(); 
		  System.out.println(status2);
		  
		  
		  File f3=new
		  File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs\\Hello"); 
		  boolean status3=f3.mkdir(); 
		  System.out.println(status3);
		  
		  
		
		File f4=new File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs\\Hello.txt" );
		boolean status4=f.delete();
		System.out.println(status4);
				  
		 
		 
			
			  File f5=new  File("C:\\Users\\srini\\Desktop\\Srini Java boot Camp-Batch-1\\Programs\\file programs");
			  
			  String [] arr=f5.list();
			  
			  for(String file : arr) { System.out.println(file); }
			  
			 
		

	}

}
