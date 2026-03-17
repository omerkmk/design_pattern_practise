package Singelton.Example1;

public class RegistryManager {
    private static RegistryManager instance;

    private RegistryManager() {

    }
    public static RegistryManager getInstance() {
        if (instance == null) {
            instance = new RegistryManager();
        }
        return instance;
    }

}
