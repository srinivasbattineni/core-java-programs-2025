
/*
   write a java program to draw diamond pattern  
   	 
   	*
   * *
  * * *
 * * * *
* * * * *
 * * * *
  * * *
   * *
    *

  
  
 
 */

package com.sriniit.patternprograms;


public class DiamondPatternDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 5;
        // upper part
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        // lower part
        for (int i = n - 1; i >= 1; i--) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

	}

}
