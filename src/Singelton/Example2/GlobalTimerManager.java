package Singelton.Example2;

public class GlobalTimerManager {
    private static GlobalTimerManager globalTimerManagerinstance =  new GlobalTimerManager();

    private GlobalTimerManager(){}
    public static GlobalTimerManager getInstance(){
        return globalTimerManagerinstance;
    }

}
