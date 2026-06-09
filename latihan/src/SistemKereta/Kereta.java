package SistemKereta;

public class Kereta {
    private String kode;
    private String nama;
    private String rute;

    public Kereta(String kode, String nama, String rute) {
        this.kode = kode;
        this.nama = nama;
        this.rute = rute;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getRute() {
        return rute;
    }

}