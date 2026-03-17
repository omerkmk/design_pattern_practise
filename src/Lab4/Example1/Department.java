package Lab4.Example1;

import java.util.ArrayList;
import java.util.List;

public class Department {
    String deptName;
    static List<Employee> employees  =  new ArrayList<Employee>();
    public void getEmployeeExceedingAdvance() {
        for (Employee e : employees) {
            int sumPayment = 0;
            for (IPayment payment : e.payments) {

            }
        }
    }


    public static class EmployeeOperations {

        public static void addEmployee(Employee emp,IPayment p) {
            employees.add(emp);
            emp.payments.add(p);
            System.out.println(emp.firstName + " departmana eklendi.");

        }
    }

    public static List<Employee> getEmployees() {
        return employees;
    }
}