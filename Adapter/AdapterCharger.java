public class AdapterCharger implements AppleCharger {
    private AndroidCharger androidCharger;

    public AdapterCharger(AndroidCharger androidCharger) {
        this.androidCharger = androidCharger;
    }

    @Override
    public void charge() {
        androidCharger.charge();
        System.out.println("Your Phone is Charging with adapter");
    }

}
