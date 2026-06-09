package exception;

public class InfoKereta implements InfoError {
    private String namaKereta;
    private int sisaKursi;

    public InfoKereta(String namaKereta, int sisaKursi) {
        this.namaKereta = namaKereta;
        this.sisaKursi = sisaKursi;
    }

    public String getNamaKereta() {
        return namaKereta;
    }

    public int getSisaKursi() {
        return sisaKursi;
    }
}
