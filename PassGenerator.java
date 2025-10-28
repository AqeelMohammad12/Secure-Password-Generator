/*
Author: Aqeel Mohamamd
Project: Password Generator in Java
Date: 4/30/2025
*/

import java.util.Scanner;
import java.util.Random;

public class PassGenerator {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		Random rand = new Random();
		
		boolean running = true;
		int input;
		int randIndex;
		
		String  yesOrNo;
		String yes = "Yes";
		String no = "No";
		
		char[] sequence = {
	            
	            '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',

	            
	            'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J',
	            'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T',
	            'U', 'V', 'W', 'X', 'Y', 'Z',

	            
	            'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
	            'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
	            'u', 'v', 'w', 'x', 'y', 'z',

	            
	            '`', '~', '!', '@', '#', '$', '%', '^', '&', '*',
	            '(', ')', '-', '_', '=', '+', '[', ']', '{', '}',
	            '\\', '|', ';', ':', '\'', '"', ',', '<', '.', '>',
	            '/', '?', ' '
	        };
		
		while (running) {
			System.out.println("Select how many characters you would like in your password: ");
			input = scnr.nextInt();
			scnr.nextLine();
			
			if (input > 0) {
				for(int i = 0; i < input; i++) {
					randIndex = rand.nextInt(95);
					System.out.print(sequence[randIndex]);
				}

				System.out.println("");

				System.out.println("Would you like generate another password? \"Yes\", or \"No\".");
				yesOrNo = scnr.nextLine();
				
				if (yesOrNo.equalsIgnoreCase(yes)) {
					running = true;
				}
				
				else if (yesOrNo.equalsIgnoreCase(no)) {
					System.out.println("Thank you for using this program!");
					running = false;
					scnr.close();
				}
			}
			else {
				System.out.println("Invalid, please select a number greater than 0.");
			}
		}
	}
}