public class AndroidFactory extends EmployeeAbstractFactory {

    @Override
    public Employee creatEmployee() {
        return new AndroidDeveloper();
    }

}
