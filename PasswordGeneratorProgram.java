import java.util.Scanner;

// Where program starts
public class PasswordGeneratorProgram {
	public static void main (String[] args) {
		Scanner input = new Scanner(System.in);

		// User enters the website
		System.out.println("Random Password Generator");
		System.out.print("Enter the website your password is for: ");
		String website = input.nextLine();

		// User enters their optional username
		System.out.println("Enter the username associate with your password (optional, press enter to skip): ");
		String username = input.nextLine();
		if (username.equals("")) {
			username = "N/A";
		}

		// User enters their password length
		System.out.println("Enter password length (between 12-20): ");
		int passwordLength = input.nextInt();
		while (passwordLength < 12 || passwordLength > 20) { // checks for any input that isnt valid
			System.out.println("Invalid length, please enter length between 12-20: ");
			passwordLength = input.nextInt();
		}
		input.nextLine(); // clears the new line created by the user hitting enter after the integer

		System.out.println("Choose which characters will be used...");
		String charactersUsed = "";
		String choice = "";

		do {
			System.out.println("Upper Case (enter y/n): ");
			choice = input.nextLine();
			// use choice to determine if uppercase will be added to charactersUsed
			if(choice.equalsIgnoreCase("y")) {
				charactersUsed += "ABCDEFGHIJKLMNOPQRSTUVWXYZ"; // adds uppercase characters to charactersUsed
			}
			else if(choice.equalsIgnoreCase("n")) { // moves onto next question without adding anything

			}
			else {
				System.out.println("Please enter a valid response (y/n): ");
			}
		} while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")); // this block will loop until user types valid input

		do {
			System.out.println("Lower Case (enter y/n): ");
			choice = input.nextLine();
			// choice determines if lowercase is added
			if(choice.equalsIgnoreCase("y")) {
				charactersUsed += "abcdefghijklmnopqrstuvwxyz"; // adds lowercase to charactersUsed
			}
			else if(choice.equalsIgnoreCase("n")) { // moves onto next question if no is selected

			}
			else {
				System.out.println("Please enter a valid response (y/n): ");
			}
		} while(!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")); // loops question until valid input is entered

		do {
			System.out.println("Numbers (enter y/n): ");
			choice = input.nextLine();
			// choice determines if numbers are added
			if(choice.equalsIgnoreCase("y")) {
				charactersUsed += "1234567890"; // adds numbers to charactersUsed
			}
			else if(choice.equalsIgnoreCase("n")) { // moves onto next question

			}
			else {
				System.out.println("Please enter a valid response (y/n): ");
			}
		} while(!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")); // loops question until valid input is entered

		do {
			System.out.println("Special Characters (enter y/n): ");
			choice = input.nextLine();
			// choice determines if special characters are used
			if(choice.equalsIgnoreCase("y")) {
				charactersUsed += ",.!@#$%^&*(){}[]<>"; // adds special characters to charactersUsed
			}
			else if(choice.equalsIgnoreCase("n")) {

			}
			else {
				System.out.println("Please enter a valid response (y/n): ");
			}
		} while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")); // question loops until valid repsponse is entered

		if ("".equals(charactersUsed)) { // if user selects no for all options, only lowercase will be added to charactersUsed by default
			charactersUsed += "abcdefghijklmnopqrstuvwxyz";
		}

		String password = Generator.passwordGenerator(charactersUsed, passwordLength); // uses the passwordGenerator method and the defined characters and length to generate password

		NewEntry myEntry = new NewEntry(website, username, password); // creates a new object to hold the website, username, and password
		System.out.println(myEntry.toString());

		do {
			System.out.println("Would you like to save this entry to a new file or an existing file? (enter new/existing): ");
			choice = input.nextLine(); // choice determines which portion of if statement executes
			if (choice.equalsIgnoreCase("new")) {
				System.out.println("Enter the name of the new file: ");
				String fileName = input.nextLine();
				FileSave.saveToFile(myEntry, fileName, true); // calls the saveToFile method to create a new file and save the myEntry object as a string
			}
			else if(choice.equalsIgnoreCase("existing")) {
				System.out.println("Enter the name of the existing file: ");
				String fileName = input.nextLine();
				FileSave.saveToFile(myEntry, fileName, false); // calls the saveToFile method to add the myEntry object to an existing file
			}
			else {
				System.out.println("Please enter a valid selection (new/existing): ");
			}
		} while (!choice.equalsIgnoreCase("new") && !choice.equalsIgnoreCase("existing")); // loops new or existing question until valid input is entered
	}
}