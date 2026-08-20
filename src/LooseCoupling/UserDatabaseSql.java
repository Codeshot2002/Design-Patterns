package LooseCoupling;

public class UserDatabaseSql implements UserDatabase{
    @Override
    public String getUserName() {
        return "User name from SQL";
    }
}
