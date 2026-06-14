package practice3;

public class Company {
    static String companyName = "Tesla";
    final int employeeID;
    String employeeName;

    Company(int someEmployeeID, String someEmployeeName){
        this.employeeName = someEmployeeName;
        this.employeeID = someEmployeeID;
    }
    static void printCompanyName(){
        System.out.println(companyName);
    }
    String getEmployeeName(){
        return this.employeeName;
    }
    void setEmployeeName(String newEmployeeName){
        this.employeeName = newEmployeeName;
    }
}
