public class ConstructorExample{
    public static void main(String[] args) {
        Employee emp1 = new Employee("Rajesh", 50_000);

        emp1.displayDetails();
        System.out.println("Program ended!!");

        Employee emp2 = new Employee(emp1);
        emp2.name = "Rohit";
        
    }
}

class Employee{
    String name;
    double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        System.out.println("Constructor executed!");
    }
    void displayDetails(){
        System.out.println("Employee Name : "+name+"\nEmployee Salary : "+salary);
    }

    public Employee(Employee emp) {
        this.name = emp.name;
        this.salary = emp.salary;
        System.out.println("Copy Constructor Executed");
    }

    
}
