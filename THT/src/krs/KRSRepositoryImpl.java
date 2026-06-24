package krs;

import database.DatabaseConnection;
import domain.KRS;

public class KRSRepositoryImpl implements KRSRepository {
    private DatabaseConnection databaseConnection;

    public KRSRepositoryImpl(DatabaseConnection databaseConnection) {
        this.databaseConnection = databaseConnection;
    }

    public void save(KRS krs) {
        databaseConnection.execute("INSERT INTO krs VALUES (...)");
    }
}