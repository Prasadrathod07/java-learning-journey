package lowleveldesign.designpattern.factorypattern;

public class DeveloperClient {
    static void main(String[] args) {
      Employee employee =  EmployeeFactory.getEmployee("ANDROID DEVELOPER");

      employee.salary();

      Employee employee2 = EmployeeFactory.getEmployee("WEB DEVELOPER");
        System.out.println(employee2.salary());
    }
}
