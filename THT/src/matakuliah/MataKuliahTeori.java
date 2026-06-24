package matakuliah;

import domain.MataKuliah;

public class MataKuliahTeori implements MataKuliah, Teori {
    private String kode;
    private String nama;
    private int sks;
    private String deskripsi;
    private String materiPokok;
    private String metodePengajaran;

    public MataKuliahTeori(String kode, String nama, int sks, String deskripsi,
            String materiPokok, String metodePengajaran) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.deskripsi = deskripsi;
        this.materiPokok = materiPokok;
        this.metodePengajaran = metodePengajaran;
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

    public String getMateriPokok() {
        return materiPokok;
    }

    public String getMetodePengajaran() {
        return metodePengajaran;
    }
}