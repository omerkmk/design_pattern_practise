package Lab4.Example1;

import java.util.ArrayList;
import java.util.List;
public class Employee {
    ArrayList<IPayment> payments = new ArrayList<>();
    ArrayList<IPayment> advances = new ArrayList<>();
    String firstName;
    String lastName;

    public Employee(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // getSalary metodu artık new Salary() diyerek bir nesne oluşturuyor
    public IPayment getSalary() {
        return new Salary();
    }

    public class Salary implements IPayment {
        private int net;
        private int tax;


        @Override
        public void paymentSalary(int net, int tax) {
            this.net = net;
            this.tax = tax;
            // Kendi bilgilerini güncelledikten sonra listeye ekle
            payments.add(this);
        }

        @Override
        public String toString() {
            return "Salary: Net=" + net + ", Tax=" + tax;
        }
    }
}