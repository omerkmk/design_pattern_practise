package Singelton.Example2;

public class Client {
    public static void main(String[] args) {
        GlobalTimerManager globalTimerManager = GlobalTimerManager.getInstance();
        GlobalTimerManager globalTimerManager2 = GlobalTimerManager.getInstance();

        if (globalTimerManager2 == globalTimerManager) {
            System.out.println("equal");
        }

        else  {
            System.out.println("not equal");
        }
    }
}
