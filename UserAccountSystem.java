class UserAccount {
    private String username;
    private String email;
    private int level;

    UserAccount(){
        this("Guest" , "Unknown", 1);
    }
    UserAccount(String username){
        this(username, "Unknown", 1);
    }
    UserAccount(String username, String email, int level){
        this.username = username;
        this.email = email;
        this.level = level;
    }

    public void displayInfo(){
        System.out.println(username + " " + email + " " + level);
    }

}


public class UserAccountSystem {
    public static void main(String[] args) {
        UserAccount u1 = new UserAccount();
        UserAccount u2 = new UserAccount("Moiz");
        UserAccount u3 = new UserAccount("Alex", "alex@example.com", 15);

        u1.displayInfo();
        u2.displayInfo();
        u3.displayInfo();
    }
}
