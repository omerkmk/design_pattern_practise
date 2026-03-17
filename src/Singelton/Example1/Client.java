package Singelton.Example1;

public class Client {
    public static void main(String[] args) {

        RegistryManager rm = RegistryManager.getInstance();
        RegistryManager rm2 = RegistryManager.getInstance();

        if (rm == rm2) {
            System.out.println("done");

        }
        else  {
            System.out.println("not done");
        }

    }

}
