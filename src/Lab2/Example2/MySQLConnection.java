package Lab2.Example2;

public class MySQLConnection implements Connection {

    @Override
    public void connection() {
        System.out.println("Connecting to MySQL database...");
    }
}