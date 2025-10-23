import java.util.Scanner;
import java.io.*;
import java.nio.file.*;

public class FileSave {
    public static void saveToFile(NewEntry myEntry, String fileName, boolean isFileNew) { 
        boolean success = false; //intializes the success variable to false 
        Scanner input = new Scanner(System.in); //creates new scanner object so user can enter input 
        
        while (!success) { // loops until success is true, meaning the myEntry object was saved to a file 
            File newFile = new File(fileName); // creates a new file object
            try {
                if(isFileNew) { // path for creating a new file to be saved to 
                    Files.writeString(
                        newFile.toPath(),
                        myEntry.toString() + "\n",
                        StandardOpenOption.CREATE);
                }
                else {
                    Files.writeString( // path for saving to an existing file
                        newFile.toPath(),
                        myEntry.toString() + "\n",
                        StandardOpenOption.APPEND);
                }
                
                success = true;
                System.out.println("Password saved successfully to " + fileName);
            }
            catch (IOException ex) { // if something is wrong with opening the file or the name is invalid, user will be prompted to enter file name again
                System.out.println("Error Message: " + ex);
                System.out.print("Try writing the file name again: ");
                fileName = input.nextLine();
            }
        }
    }
}