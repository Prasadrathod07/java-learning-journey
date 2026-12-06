package lowleveldesign.designpattern.factorypattern;

public class AndroidDeveloper implements Employee{
    @Override
    public int salary() {
        System.out.println("Getting Android developer salary");
        return 50000;

//        return salaryRepository.getSalary("ANDROID")
    }
}
