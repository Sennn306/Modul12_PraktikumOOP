package database;

public class NoSQLConnection implements DatabaseConnection {
    private String endpoint;
    private String region;
    private boolean connected;

    public NoSQLConnection(String endpoint, String region) {
        this.endpoint = endpoint;
        this.region = region;
        this.connected = false;
    }

    public void connect() {
        this.connected = true;
        System.out.println("Terhubung ke NoSQL Cloud: " + endpoint + " [" + region + "]");
    }

    public void disconnect() {
        this.connected = false;
        System.out.println("Terputus dari NoSQL Cloud");
    }

    public boolean isConnected() {
        return connected;
    }

    public void execute(String query) {
        if (!connected) {
            throw new IllegalStateException("Database belum terhubung");
        }
        System.out.println("Executing NoSQL: " + query);
    }
}