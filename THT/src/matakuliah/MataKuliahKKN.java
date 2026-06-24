package matakuliah;

import domain.MataKuliah;

public class MataKuliahKKN implements MataKuliah, KKN {
    private String kode;
    private String nama;
    private int sks;
    private String deskripsi;
    private String lokasiLapangan;
    private String dosenPembimbingLapangan;
    private int durasiHari;

    public MataKuliahKKN(String kode, String nama, int sks, String deskripsi,
            String lokasiLapangan, String dosenPembimbingLapangan,
            int durasiHari) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.deskripsi = deskripsi;
        this.lokasiLapangan = lokasiLapangan;
        this.dosenPembimbingLapangan = dosenPembimbingLapangan;
        this.durasiHari = durasiHari;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getLokasiLapangan() {
        return lokasiLapangan;
    }

    public String getDosenPembimbingLapangan() {
        return dosenPembimbingLapangan;
    }

    public int getDurasiHari() {
        return durasiHari;
    }
}