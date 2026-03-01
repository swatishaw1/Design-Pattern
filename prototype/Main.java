public class Main {
    public static void main(String[] args) throws Exception {
        NetworkConnections networkConnections = new NetworkConnections();
        networkConnections.setIP("159.255.59.32");
        networkConnections.loadImpData();
        System.out.println(networkConnections);
        NetworkConnections networkConnections1 = (NetworkConnections) networkConnections.clone();
        networkConnections.getDomains().remove(0);
        System.out.println(networkConnections);
        System.out.println(networkConnections1);
    }
}
