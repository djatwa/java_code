package learning.java8EmployeeLogic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeTest {
    public static void main(String[] args) {
        List<Employee> employeeList = new ArrayList<>();
        Employee emp1 = new Employee();
        emp1.setId("3");
        emp1.setCity("Hyderabad");
        emp1.setName("Arun");
        Employee emp2 = new Employee();
        emp2.setId("4");
        emp2.setCity("Banglore");
        emp2.setName("Laxman");
        Employee emp3 = new Employee();
        emp3.setId("5");
        emp3.setCity("Banglore");
        emp3.setName("Kalyan");
        Employee emp4 = new Employee();
        emp4.setId("2");
        emp4.setCity("Ujjain");
        emp4.setName("Dinesh");
        Employee emp5 = new Employee();
        emp5.setId("1");
        emp5.setCity("Indoor");
        emp5.setName("Jyoti");
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);
        employeeList.add(emp4);
        employeeList.add(emp5);
        // grouping by employee object based on city
        List<Map.Entry<String, List<Employee>>> ans = employeeList.stream().collect(Collectors.groupingBy(Employee::getCity)).
                entrySet().stream().filter(entry->entry.getValue().equals("Ujjain")).collect(Collectors.toList());
        System.out.println(ans);
        List<Employee> ans1 = employeeList.stream().
                sorted(Comparator.comparing(Employee::getName)).
                collect(Collectors.toList());
        System.out.println(ans1);

    }
}
