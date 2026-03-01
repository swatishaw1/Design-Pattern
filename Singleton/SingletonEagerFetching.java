public class SingletonEagerFetching {
    // The prolem here is the object is created at compile time though we need it or
    // not
    private static SingletonEagerFetching singletonEagerFetching = new SingletonEagerFetching();

    public static SingletonEagerFetching getSingletonEagerFetching() {
        return singletonEagerFetching;
    }
}
