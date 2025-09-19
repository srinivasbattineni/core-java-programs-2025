/* write a java program to print  inverted Left Angle Triangle
 
* * * * *
  * * * *
    * * *
      * *
        *
      
 */


package com.sriniit.patternprograms;

public class InvertedLeftAngleTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int n = 5; // number of rows

        for (int i = 0; i < n; i++) {
            // print leading spaces
            for (int j = 0; j < i; j++) {
                System.out.print("  "); // two spaces for alignment
            }
            // print stars
            for (int k = i; k < n; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

	}

}
