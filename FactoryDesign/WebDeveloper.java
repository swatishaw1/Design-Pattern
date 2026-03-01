public class WebDeveloper implements Employee {

    @Override
    public int salary() {
        return 100000;
    }

    @Override
    public String name() {
        System.out.println("I AM A WEB DEVELOPER");
        return "WEB DEVELOPER";
    }

}
