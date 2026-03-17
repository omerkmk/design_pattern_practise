package Lab2.Example2;

public class DatabaseConnectionFactory {
    Connection createConnection(ConnectionType connectionType) {
        switch (connectionType) {
            case MYSQL :
                return new MySQLConnection();
            case POSTGRESQL :
                return new PostgreSQLConnection();
            default :
                System.out.println("Unknown connection type");
            return  null;
        }

    }
}
