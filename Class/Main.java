public class Main{
    public static void main(String[] args) {
        Employee harsh = new Employee();
        Employee prajwal = new Employee();

        System.out.println(harsh.empId);
        System.out.println(harsh.name);
        System.out.println(harsh.salary);

        // Harsh
        harsh.empId = 01;
        harsh.name = "Harsh";
        harsh.salary = 40000.000;

        // System.out.println(harsh.empId);
        // System.out.println(harsh.name);
        // System.out.println(harsh.salary);

        System.out.println();
        
        // Prajwal
        prajwal.empId = 02;
        prajwal.name = "prajwal";
        prajwal.salary = 50000.000;

        // System.out.println(prajwal.empId);
        // System.out.println(prajwal.name);
        // System.out.println(prajwal.salary);
        
        harsh.printDetails();
        prajwal.printDetails();
    }
}

class Employee{
    int empId;
    String name;
    double salary;

    void printDetails(){
        System.out.println(empId);
        System.out.println(name);
        System.out.println(salary);
    }
}