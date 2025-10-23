public class NewEntry { // creates an object called newEntry for each portion of the password entry to be saved to 
    String website;
    String username;
    String password;
    // constructor for object
    public NewEntry(String website, String username, String password) {
        this.website = website;
        this.username = username;
        this.password = password;
    }
    
    @Override // writes out object as a string 
    public String toString() {
        return "Website: " + website + "\n"
        + "Username: " + username + "\n"
        + "Password: " + password;
    }
}