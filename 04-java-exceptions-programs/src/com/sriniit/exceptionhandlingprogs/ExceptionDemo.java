package com.sriniit.exceptionhandlingprogs;

public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		
		int i=10;
		
		String s=null;
		
		int[] arr= {10,20,30};		
		
		System.out.println(i/2);
		
		try {
			System.out.println(i/0);
			//System.out.println(s.length());
			
			//System.out.println(arr[3]);
			
		}
		
		/*
		 * catch (ArithmeticException e) { // TODO: handle exception
		 * e.printStackTrace(); }
		 */
		catch (NullPointerException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		/*catch (ArrayIndexOutOfBoundsException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}*/
		
		System.out.println("Hello");
		

	}

}
