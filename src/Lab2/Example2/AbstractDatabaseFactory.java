package Lab2.Example2;

public interface AbstractDatabaseFactory {
    Connection createStandartConnection();
    Connection createPooledConnection();
    void DatabaseConnetion(String type);

}
