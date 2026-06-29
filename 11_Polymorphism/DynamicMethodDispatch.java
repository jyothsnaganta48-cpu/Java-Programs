
class Employee {
    double calculateSalary() {
        return 0;
    }
}

class Manager extends Employee {
    @Override
    double calculateSalary() {
        return 80000;
    }
}

class Developer extends Employee {
    @Override
    double calculateSalary() {
        return 60000;
    }
}

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        Employee[] employees = new Employee[2];
        employees[0] = new Manager();
        employees[1] = new Developer();

        for (Employee emp : employees) {
            System.out.println("Salary: " + emp.calculateSalary());
        }
    }
}


