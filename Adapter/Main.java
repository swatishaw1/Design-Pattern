public class Main {
    public static void main(String[] args) {
        AndroidCharger andCharger = new DKCharger();
        AppleCharger charger = new AdapterCharger(andCharger);
        Iphone iphoen = new Iphone(charger);
        iphoen.chargePhone();
    }
}