package employee;

abstract class Employee{
    public String name;
    public int id;
    public String department;
    private int pay;

    public Employee(String name,int id,String department){
        this.name =name;
        this.id=id;
        this.department=department;
    }
    abstract double calculatePay();
    void show_detail(){
        System.out.println("Name " + name + "ID : "+id+" Department: "+department );

    }
}

class fullEmployee extends  Employee{
    double fixedSalary;
    public fullEmployee(String name,int id,String department,int fixedSalary){
        super(name, id, department);
        this.fixedSalary=fixedSalary;
        }
    double calculatePay(){
        return fixedSalary;
    }

}
class partTimeEmployee extends Employee{
    double hourlySalary;
    int hoursWorked;
    public partTimeEmployee(String name,int id,String department,int hoursWorked,int hourlySalary){
        super(name, id, department);
        this.hourlySalary=hourlySalary;
        this.hoursWorked=hoursWorked;
    }
    double calculatePay(){
        return hourlySalary*hoursWorked;
    }
}
class contractEmployee extends Employee{
    public String projectName;
    public double contractAmount;

    public contractEmployee(String name,int id,String department,String projectName,double contractAmount){
        super(name, id, department);
        this.projectName=projectName;
        this.contractAmount=contractAmount;
    }
    double calculatePay(){
    return contractAmount;
    }
}
public class EmployeeManagement {
    public static void main(String[] args){
        Employee Fulltime=new fullEmployee("fahad",59,"swe",500);
        Employee PartTime = new partTimeEmployee("abid",40,"swe",5,120);
        Employee contract = new contractEmployee("kabir",06,"swe","BuildGame",1500);
        Fulltime.show_detail();
        System.out.println("salary " + Fulltime.calculatePay());
        PartTime.show_detail();
        System.out.println("salary " + PartTime.calculatePay());
        contract.show_detail();
        System.out.println("salary " + contract.calculatePay());

    }
}
