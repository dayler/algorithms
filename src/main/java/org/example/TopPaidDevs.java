/**
 * Not Found
 */
package org.example;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class TopPaidDevs {

    static List<Employee> employees = List.of(
            new Employee("Alice", "Engineering", 120000),
            new Employee("Bob", "Sales", 90000),
            new Employee("Charlie", "Engineering", 150000),
            new Employee("David", "Engineering", 110000),
            new Employee("Eve", "Engineering", 160000)
    );

    public static void main(String[] args) {
        System.out.println("Top paid employees:" + getTopPaidDevs(employees));
    }

    public record Employee(String name, String department, double salary) {
        @Override
        public String toString() {
            return String.format("{name: %s, department: %s, salary: %.2f}", name, department, salary);
        }
    }

    static List<Employee> getTopPaidDevs(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return Collections.emptyList();
        }
        return employees.stream()
                .filter(e -> e.department().equalsIgnoreCase("Engineering"))
                .sorted((e1, e2) -> Double.compare(e2.salary(), e1.salary()))
                .limit(3)
                .collect(Collectors.toUnmodifiableList());
    }
}
