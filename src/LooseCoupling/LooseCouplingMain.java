package LooseCoupling;

public class LooseCouplingMain {
    public static void main(String[] args) {
        //Using mongodb
        UserDatabase mongoDatabase = new UserDatabaseMongo();
        UserManager userManagerMongo = new UserManager(mongoDatabase);
        System.out.println("Data from mongodb : " + userManagerMongo.getUserName());

        UserDatabase sqlDatabase = new UserDatabaseSql();
        UserManager userManagerSql = new UserManager(sqlDatabase);
        System.out.println("Data from SQL : " + userManagerSql.getUserName());
    }
}
