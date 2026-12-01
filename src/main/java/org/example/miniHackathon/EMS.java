package org.example.miniHackathon;

import javax.management.openmbean.CompositeDataSupport;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Employee{
    String name;
    int salary;
    int id;

    Employee(int id,String n,int s){
        this.name = n;
        this.salary = s;
        this.id = id;
    }

    public int getId() {return id; }
    public int getSalary() {return salary; }
    public String getName() {return name; }

    public void setName(String name){
        this.name = name;
    }
    public void printName(){
        System.out.println(name);
    }

}
public class EMS {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Abhiraj Singh", 50000));
        employees.add(new Employee(102, "Lavish Patidar", 45000));
        employees.add(new Employee(103, "Divyanshu Singh Chouhan", 25000));
        employees.add(new Employee(104, "Harshit Pawar", 100000));
        employees.add(new Employee(105, "Chahak Batham", 15000));


        Predicate<Employee> salaryGreaterThan40k = e -> e.getSalary() > 40000;
        for (int i = 0; i < employees.size(); i++) {
            if (salaryGreaterThan40k.test(employees.get(i))) {
                Employee emp = employees.get(i);
//                System.out.println(emp.id + " " +emp.getName() + " " + emp.getSalary());
            }
        }

        Function<String, String> convert = name -> name.toUpperCase();
        for (int i = 0; i < employees.size(); i++) {
//            Employee emp = employees.get(i);
//            emp.setName(convert.apply(emp.name));
//            System.out.println(emp.id + " " +emp.name + " " + emp.getSalary());
        }

        Consumer<Employee> displayEmployees = e -> {
            System.out.print("ID: " + e.getId());
            System.out.print(" Name: " + e.getName());
            System.out.print(" Salary: " + e.getSalary());
            System.out.println();
        };
        //Displaying Employees
//        employees.forEach(displayEmployees);

        //supplying a default employee name
        Supplier<String> defaultNameSupplier = () -> "default name";
        Supplier<Employee> defaultEmpName = () -> {
            return new Employee(0, defaultNameSupplier.get(), 0);
        };
        displayEmployees.accept(defaultEmpName.get());

        //Displaying method name using method reference
//        employees.forEach(Employee::printName);
    }
}