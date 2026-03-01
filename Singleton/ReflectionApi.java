// Prevent breaking Singleton Class
//Way 1
// public class ReflectionApi {

//     private static ReflectionApi reflectionApi;

//     private ReflectionApi() {
//         if (reflectionApi != null) {
//             throw new RuntimeException("You are violating Singleton");
//         }
//     }

//     // We can't do method synchronization as it has
//     public static ReflectionApi getReflectionApi() {
//         if (reflectionApi == null) {
//             synchronized (SingletonLazyFetching.class) {
//                 if (reflectionApi == null)
//                     reflectionApi = new ReflectionApi();
//             }
//         }
//         return reflectionApi;
//     }

// }

// Way 2
public enum ReflectionApi {
    INSTANCE;
}