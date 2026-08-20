package LooseCoupling;

public class UserManager {
    private final UserDatabase userDatabase;
    public UserManager(UserDatabase userDatabase) {
        this.userDatabase = userDatabase;
    }
    public String getUserName(){
        return userDatabase.getUserName();
    }
}
