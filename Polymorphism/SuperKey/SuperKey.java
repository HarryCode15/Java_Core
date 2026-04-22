public class SuperKey{
    public static void main(String[] args) {
        Manager manager = new Manager("MAQ", "IT");

        System.out.println("\nManager detials: ");
        manager.getFullDetials();
    }
}

class Employee{
    String company;
    Employee(String company){
        this.company = company;
        System.out.println("Employee Constructor Called.");
    }

    void getDetails(){
        System.out.println("Company: "+company);
    }
}

class Manager extends Employee{
    String department;

    Manager(String company, String department){
        super(company);

        this.department = department;
        System.out.println("Manager Constructor Called.");
    }

    void getFullDetials(){
        super.getDetails();
        System.out.println("Department: "+department);
    }

}