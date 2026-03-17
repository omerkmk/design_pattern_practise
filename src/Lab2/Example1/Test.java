package Lab2.Example1;

public class Test {
    public static void main(String[] args) {

            Connection mysql = null;
            DatabaseConnectionFactory databaseConnectionFactory = new DatabaseConnectionFactory();
            mysql = databaseConnectionFactory.createConnection(ConnectionType.MYSQL);
            mysql.connection();




    }

}
