/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: ESP Perception Game
 * Due: 09/17/2025
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or
* any source. I have not given my code to any student.
 * Print your Name here: Chibogwu Onyeabo
*/


package cmsc203;
import java.util.Scanner;
import java.util.Random;

public class Colors {

	public static void main(String[] args) {
		
		
		// student intro
		Scanner input = new Scanner(System.in);
		System.out.print("Please enter your first and last name: ");
		String name = input.nextLine();
		
		System.out.print("Please enter your MC M#: ");
		String Mnumber = input.nextLine();
		
		System.out.print("Describe yourself in one sentence.");
		String desc = input.nextLine();
		
		int score = 0;
		
		// creates list for the program, computer makes a choice
		final String[] colorsList = {"RED", "ORANGE", "YELLOW", "GREEN", "BLUE", "PURPLE"};
		Random rand = new Random();
		System.out.println("Welcome to my guessing game!");
		
		//loop for game, ten rounds
		for(int i = 0; i < 10; i++) {
			int listIndex = rand.nextInt(colorsList.length);
			String actual = colorsList[listIndex];
			System.out.println("Round " + (i+1));
			System.out.println("I'm thinking of a color: Red, Orange, Yellow, Green, Blue, or Purple?");
			System.out.print("Enter your guess: ");
			
			String guess = input.nextLine();
			
			System.out.print("\nI was thinking of " + actual + "\n");

			String newGuess = guess.toLowerCase();
			String newActual = actual.toLowerCase();
			if(newGuess .equals (newActual)) {
				score += 1;
				
			}
			
			
		}
		
		// game conclusion
		System.out.println("\nGame Over");
		System.out.println("You guessed " + score + " out of 10 correctly.");
		System.out.println("Student Name: " + name);
		System.out.println("MNumber: " + Mnumber);
		System.out.println("User Description: " + desc);
		
		
		
		System.exit(237);
	}
	

}
