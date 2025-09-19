/*
	Q) Write a java program to print below pattern using loops
	
	*
	* *
	* * *
	* * * *
	* * * * *
	
	 */

/*
package com.sriniit.loopsprogs;
class NestedLoopDemo {

	public static void main(String... args){
		
			for ( int i = 1; i <=5 ; i++ ){

				for ( int j = 1; j <= i ; j++ ){
						System.out.print("* ");
				}
				System.out.println();
			}
	}

}

*/

package com.sriniit.loopsprogs;
public class NestedLoopDemo {

    public static void main(String[] args) {
        
        int rows = 5;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows; j++) {
                // Print space if column number is less than required stars
                if (j <= rows - i) {
                    System.out.print("  "); // Two spaces for alignment
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println(); // Move to next line
        }
    }
}

//o/p

  /*   	* 
      * * 
    * * * 
  * * * * 
* * * * *
 
 */
