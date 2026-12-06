package lowleveldesign.designpattern.factorypattern;

public class EmployeeFactory {

    //get the employee
    public static Employee getEmployee(String employeeType){
        if(employeeType.trim().equalsIgnoreCase("ANDROID DEVELOPER")){
            return new AndroidDeveloper();
        } else if (employeeType.trim().equalsIgnoreCase("WEB DEVELOPER")) {
            return new WebDeveloper();
        }else {
            return null;
        }
    }

}
