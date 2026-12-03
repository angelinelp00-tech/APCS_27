/*
 *	Author:  Angeline Peng
 *  Date: 12/3/26
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a first name and last name with a space in the middle: ");
		String fullName = sc.nextLine();

		System.out.println("The last name is: " + fullName.substring(fullName.indexOf(" ")));

		
	}
}
