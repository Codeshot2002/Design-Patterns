package TightCoupling;

public class UserManager {
    // Instantiation inside service class
    private UserDatabaseMongo database = new UserDatabaseMongo();
    private UserDatabaseSql database2 = new UserDatabaseSql();
    public String getUserName(){
        return database.getUserName();
    }
}
