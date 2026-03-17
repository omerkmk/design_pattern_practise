package Lab5.Example2;

public class DataBaseCon {
    private static DataBaseCon instance;


    private DataBaseCon() {
        System.out.println("Creating DataBaseCon");
    }
    public static DataBaseCon getInstance() {
        if (instance == null) {
            instance = new DataBaseCon();
        }
        return instance;
    }


}
