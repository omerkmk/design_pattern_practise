package Lab2.Example2;

public class PostgreSQLConnection implements Connection {
    @Override
    public void connection() {
        System.out.println("Connecting to PostgreSQL database...");
    }
}
