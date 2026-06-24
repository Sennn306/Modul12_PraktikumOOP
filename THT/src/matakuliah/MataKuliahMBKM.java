package matakuliah;

import domain.MataKuliah;

public class MataKuliahMBKM implements MataKuliah, MBKM {
    private String kode;
    private String nama;
    private int sks;
    private String deskripsi;
    private String mitraMBKM;
    private String jenisProgramMBKM;
    private int konversiSKS;

    public MataKuliahMBKM(String kode, String nama, int sks, String deskripsi,
            String mitraMBKM, String jenisProgramMBKM, int konversiSKS) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.deskripsi = deskripsi;
        this.mitraMBKM = mitraMBKM;
        this.jenisProgramMBKM = jenisProgramMBKM;
        this.konversiSKS = konversiSKS;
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

    public String getMitraMBKM() {
        return mitraMBKM;
    }

    public String getJenisProgramMBKM() {
        return jenisProgramMBKM;
    }

    public int getKonversiSKS() {
        return konversiSKS;
    }
}