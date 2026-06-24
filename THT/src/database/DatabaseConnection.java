package database;

public interface DatabaseConnection {
    void connect();

    void disconnect();

    boolean isConnected();

    void execute(String query);
}