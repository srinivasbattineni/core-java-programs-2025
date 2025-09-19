
/*Write a java program to print Right Triangle Star Pattern*
*
* *
* * *
* * * *
* * * * *

*/

package com.sriniit.patternprograms;
public class RightTriangle {

		public static void main(String... args) {

				for( int i = 1; i<=5 ; i ++ ){
					
					for( int j = 1; j<=i ; j++ ){
							System.out.print ("* ");
					}

					System.out.println();
				}
		}
}