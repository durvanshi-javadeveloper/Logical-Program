package stringlogic;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaxSalaryByDepartment {
    public static void main(String[] args) {
        List<Employee> empList = List.of(
                new Employee("Durva","HR",20000l),
                new Employee("Durva-2","HR",25000l),
                new Employee("Vedu","IT",23000l),
                new Employee("Vedu-2","IT",28000l),
                new Employee("xyz","Account",25000l),
                new Employee("xyz-2","Account",30000l)
        );

         empList.stream().collect(
                Collectors.groupingBy(
                        e -> e.getDepartment(),
                        Collectors.maxBy(Comparator.comparingLong(Employee::getSalary))
                )).forEach((k,v)-> System.out.println(k+" : "+v.get().salary));

    }
}
