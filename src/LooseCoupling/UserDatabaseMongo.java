package LooseCoupling;

public class UserDatabaseMongo implements UserDatabase {
    @Override
    public String getUserName() {
        return "User name from mongo";
    }
}
