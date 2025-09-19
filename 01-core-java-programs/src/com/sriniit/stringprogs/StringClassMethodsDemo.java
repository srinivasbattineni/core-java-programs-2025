package com.sriniit.stringprogs;

public class StringClassMethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//String str1="Solutions";
	//	String str1=str.replace("Srini-IT","Solutions");
		
		//cahrAt()---  to get the character based on given index
		//length()----> To get the size of the String we use length() method
	    // concat()----->We use concat method to concatenating of 2 strings
		//equals()----To compare the content of 2 strings we equals() method
		//replace()----to replace characters/word with other characters or word we use replace() method
		
		//toUpperCase()
		// toLowerCase()------to change the give string is either uppercase or lower case 
		//we use toUpperCase() or toLowerCase() methods
		
		//indexOf ( ) ----> To get first occurrence of char
		//lastIndexOf ( ) ---> to get last occurrence of char
		
		//substring ( ) ---> It is used to get some part of the string. It will take start index & end index.
		
		//split ( ) => It is used to split the string based on delimiter (seperator) 
		
		// valueOf ( )  -> It is used convert any type value into String type
		
		//startsWith ( )   =>  It is used to check given String is starting with particular char(s) or not
		
		//trim ( )    ==>  It is used to remove starting and ending spaces of String
		
		//intern ( ) -----> It is used to access the object from scp
		
		// toString ( ) ----> It is used to convert object into string format.
		
		//toCharArray ( )------> This method is used to convert String to char array




		

//		String str="Srini-IT-Solutions";
//		String str1=str.intern();

		//	System.out.println(str.charAt(6));
		//	System.out.println(str.length());
		//	System.out.println(str.concat("-"+str1));		
		//System.out.println(str.equals(str1));
		//	System.out.println(str.toUpperCase());
		//	System.out.println(str.toLowerCase());		
		//System.out.println ( str.indexOf('a') ) ;
		//System.out.println ( str.lastIndexOf('a') )
		
	//	System.out.println(str.substring(6, 8)); 
//		System.out.println(str.substring(0,1));
		
		//String [ ] arr = str.split (" ");
		
	//	System.out.println(Arrays.toString(arr));
		
//		int a=10; int b=20;
//		System.out.println(a+b);
//		
//		String a1="10";
//		String b1="20";
//		System.out.println(a1+b1);
//		
//		System.out.println(String.valueOf(a)+String.valueOf(b));
		//System.out.println(str.startsWith("S"));
		
	//	System.out.println(str.trim());
		
		//System.out.println(str==str1);
		
		String str="srini";
		char arr[ ]  = str.toCharArray ( );
		
		String[] str2= {"Hi", "Hello","How are you"};

		//System.out.println(str.toCharArray());
		
		//[s,r,i,n,i]
		
//		for(int i=0; i<arr.length;i++)
//		{
//		System.out.println(arr[i]+",");
//		}
		
		for(Character s:arr) {
			System.out.println(s);
		}
		
		for(String str3:str2) {
			System.out.println(str3);
		}

	}
}
