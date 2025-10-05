package interview;

import java.lang.reflect.Array;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TetsSelf<K,V> extends LinkedHashMap<K,V>{

    public static void main(String[] args) {
       List<Employee> empList = Arrays.asList(
               new Employee(1,"dineshss","it",2000.0),
               new Employee(2,"vikassss","hr",4000.0),
               new Employee(3,"jyoti","mech",6000.0),
               new Employee(4,"hareshsssss","nonit",8000.0)) ;
        System.out.println();
    }

}
class Employee{
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartemnt() {
        return departemnt;
    }

    public double getSalary() {
        return salary;
    }

    public Employee(int id, String name, String departemnt, double salary) {
        this.id = id;
        this.name = name;
        this.departemnt = departemnt;
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Double.compare(employee.salary, salary) == 0 && id == employee.id && Objects.equals(departemnt, employee.departemnt) && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(departemnt, salary, id, name);
    }

    private String departemnt;
    private double salary;
    private int id;
    private String name;

    @Override
    public String toString() {
        return "Employee{" +
                "departemnt='" + departemnt + '\'' +
                ", salary=" + salary +
                ", id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

