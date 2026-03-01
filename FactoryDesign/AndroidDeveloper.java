public class AndroidDeveloper implements Employee {

    @Override
    public int salary() {
        return 120000;
    }

    @Override
    public String name() {
        System.out.println("I AM A ANDROID DEVELOPER");
        return "ANDROID DEVELOPER";
    }
}
