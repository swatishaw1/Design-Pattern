
import java.io.Serializable;

public class SingletonLazyFetching implements Serializable, Cloneable {

    private static SingletonLazyFetching singletonLazyFetching;

    private SingletonLazyFetching() {

    }

    // We can't do method synchronization as it has
    public static SingletonLazyFetching getSingletonLazyFetching() {
        if (singletonLazyFetching == null) {
            synchronized (SingletonLazyFetching.class) {
                if (singletonLazyFetching == null)
                    singletonLazyFetching = new SingletonLazyFetching();
            }
        }
        return singletonLazyFetching;
    }

    public Object readResolve() {
        return singletonLazyFetching;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return singletonLazyFetching;
        // return super.clone();
    }
}
