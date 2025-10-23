import java.util.Random;

public class Generator {
    public static String passwordGenerator(String charactersUsed, int passwordLength) {
        StringBuilder password = new StringBuilder(); //StringBuilder is better than an array or string because it can be appended
        
        for (int i = 0; i < passwordLength; i++) { // loop executes for each character of password defined by passwordLength
            Random rand = new Random(); // creates a new random object to be used each time the method is called 
            int randomIndex = rand.nextInt(charactersUsed.length()); // generates a random number to be used as the index of charactersUsed
            char randomCharacter = charactersUsed.charAt(randomIndex); // chooses the character at the index selected by randomIndex
            password.append(randomCharacter); // adds the character to the password StringBuilder
        }
        
        
        return password.toString(); // returns the password as a string whenever the method is called, in this case to be saved in the password variable 
    }
}