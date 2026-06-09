package exception;

public class TiketHabisException extends Exception {
    private InfoError info;

    public TiketHabisException(String pesan, InfoKereta info) {
        super(pesan);
        this.info = info;
    }

    public InfoError getInfo() {
        return info;
    }
}