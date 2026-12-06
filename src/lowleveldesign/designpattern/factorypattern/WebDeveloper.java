package lowleveldesign.designpattern.factorypattern;

public class WebDeveloper implements Employee{
    @Override
    public int salary() {
        System.out.println("Web Developer Salary");
        return 45000;
    }
}
