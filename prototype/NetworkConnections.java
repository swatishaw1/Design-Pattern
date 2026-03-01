import java.util.ArrayList;
import java.util.List;

public class NetworkConnections implements Cloneable {
    private String IP;
    private String getImpData;
    private List<String> domains = new ArrayList<>();

    public String getIP() {
        return IP;
    }

    public List<String> getDomains() {
        return domains;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    // // This is used for Clone and Shallow Copy
    // @Override
    // protected Object clone() throws CloneNotSupportedException {
    // return super.clone();
    // }

    // This is For deep copy
    @Override
    protected Object clone() throws CloneNotSupportedException {
        NetworkConnections networkConnections = new NetworkConnections();
        networkConnections.setGetImpData(this.getGetImpData());
        networkConnections.setIP(this.getIP());
        for (String d : this.getDomains()) {
            networkConnections.getDomains().add(d);
        }
        return networkConnections;
    }

    public String getGetImpData() {
        return getImpData;
    }

    public void setGetImpData(String getImpData) {
        this.getImpData = getImpData;
    }

    public void loadImpData() throws InterruptedException {
        this.getImpData = "Vey Imp Things";
        domains.add("www.google.com");
        domains.add("Www.facebook.com");
        domains.add("www.instagram.com");
        // Thread.sleep(5000);
    }

    @Override
    public String toString() {
        return "NetworkConnections [IP=" + IP + ", getImpData=" + getImpData + ", domains=" + domains + "]";
    }
}
