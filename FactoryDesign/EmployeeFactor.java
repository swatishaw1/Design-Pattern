public class EmployeeFactor {
    // Factory Method Design
    // public static Employee getEmployee(String empType) {
    // if (empType.trim().equalsIgnoreCase("ANDROID DEVELOPER")) {
    // return new AndroidDeveloper();
    // } else if (empType.trim().equalsIgnoreCase("WEB")) {
    // return new WebDeveloper();
    // }
    // return null;
    // }

    //// Factory method abstract design
    public static Employee getEmployee(EmployeeAbstractFactory factory) {
        return factory.creatEmployee();
    }
}
