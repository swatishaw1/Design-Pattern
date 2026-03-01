
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        YT yt = new YT();
        Subscriber aman = new Subscriber("Aman");
        Subscriber raman = new Subscriber("Raman");
        yt.subscribe(aman);
        yt.subscribe(raman);
        yt.notifyChanges("New Video Uploaded");
        System.out.println("1.Video Upload");
        System.out.println("2.New Subscriber");
        System.out.println("3.Exit");
        System.out.println("4.UnSubscribe");
        Scanner sc = new Scanner(System.in);
        while (true) {
            int c = Integer.parseInt(sc.nextLine());
            if (c == 1) {
                System.out.print("Enter new Video title: ");
                String VideoTitle = sc.nextLine();
                yt.notifyChanges(VideoTitle);
            } else if (c == 2) {
                System.out.println("Enter the name of Subscriber: ");
                String name = sc.nextLine();
                Subscriber subs = new Subscriber(name);
                yt.subscribe(subs);
            } else if (c == 3) {
                System.out.println("Thank You for Using this App.");
                break;
            } else if (c == 4) {
                System.out.println("Enter the name of Unsubscriber: ");
                String name = sc.nextLine();
                Subscriber subs = new Subscriber(name);
                yt.unSubscribe(subs);
            } else {
                System.out.println("Wrong Input");
            }
        }
    }
}
