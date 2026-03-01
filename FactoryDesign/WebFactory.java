public class WebFactory extends EmployeeAbstractFactory {
    @Override
    public Employee creatEmployee() {
        return new WebDeveloper();
    }
}
