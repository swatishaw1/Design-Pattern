
public class Main {
    public static void main(String[] args) throws Exception {
        // System.out.println("Lazy Fetching: ");
        System.out.println(SingletonLazyFetching.getSingletonLazyFetching().hashCode());
        System.out.println(SingletonLazyFetching.getSingletonLazyFetching().hashCode());

        // System.out.println("Eager Fetching: ");
        System.out.println(SingletonEagerFetching.getSingletonEagerFetching().hashCode());
        System.out.println(SingletonEagerFetching.getSingletonEagerFetching().hashCode());

        System.out.println("Via Reflaction Api: ");
        System.out.println("Singleton Class Breaking: ");
        // Way 1
        // ReflectionApi reflectionApi2 = ReflectionApi.getReflectionApi();
        // Way 2
        ReflectionApi reflectionApi1 = ReflectionApi.INSTANCE;
        System.out.println(reflectionApi1.hashCode());

        // System.out.println("Decentralization: ");
        // Constructor<ReflectionApi> reConstructor =
        // ReflectionApi.class.getDeclaredConstructor();
        // reConstructor.setAccessible(true);
        // ReflectionApi reflectionApi2 = reConstructor.newInstance();
        // System.out.println(reflectionApi2.hashCode());

        // Deserialization
        // SingletonLazyFetching singletonLazyFetching =
        // SingletonLazyFetching.getSingletonLazyFetching();
        // System.out.println(singletonLazyFetching.hashCode());
        // ObjectOutputStream oos = new ObjectOutputStream(new
        // FileOutputStream("abc.ob"));
        // oos.writeObject(singletonLazyFetching);

        // ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
        // SingletonLazyFetching singletonLazyFetching1 = (SingletonLazyFetching)
        // ois.readObject();
        // System.out.println(singletonLazyFetching1.hashCode());

        // Cloning
        System.out.println("Clonning: ");
        SingletonLazyFetching singletonLazyFetching = SingletonLazyFetching.getSingletonLazyFetching();
        System.out.println(singletonLazyFetching.hashCode());
        SingletonLazyFetching lazyFetching = (SingletonLazyFetching) singletonLazyFetching.getSingletonLazyFetching()
                .clone();
        System.out.println(lazyFetching.hashCode());
    }
}
