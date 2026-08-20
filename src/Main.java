import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("Umang",41666);
        Employee e2 = new Employee("Mahesh",35000);
        Employee e3 = new Employee("Ipsit",175000);
        Employee e4 = new Employee("Manoj",175000);
        List<Employee> employees = getHighestSalaryEmployees(Arrays.asList(e1,e2,e3,e4));
        System.out.println(employees);
    }
    public static List<Employee> getHighestSalaryEmployees(List<Employee> employees){
        if (employees.isEmpty()){ return new ArrayList<>(); }
        List<Employee> highestSalaryEmployees = new ArrayList<>();
        int maxSalary = employees.stream()
                .mapToInt(e -> e.salary)
                .max()
                .orElse(0);
        return employees.stream().filter(x -> x.salary == maxSalary).collect(Collectors.toList());
    }
}