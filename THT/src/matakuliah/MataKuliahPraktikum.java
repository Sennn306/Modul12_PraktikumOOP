package matakuliah;

import domain.MataKuliah;

/**
 * LSP: Implementasi spesifik Praktikum
 * ISP: Hanya implementasi interface yang relevan
 */
public class MataKuliahPraktikum implements MataKuliah, Praktikum {
    private String kode;
    private String nama;
    private int sks;
    private String deskripsi;
    private String laboratorium;

    public MataKuliahPraktikum(String kode, String nama, int sks,
            String deskripsi, String laboratorium) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.deskripsi = deskripsi;
        this.laboratorium = laboratorium;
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

    public void alokasiAsistenLab() {
        System.out.println("Asisten lab dialokasikan untuk " + nama);
    }

    public void cekPeralatanPraktikum() {
        System.out.println("Peralatan praktikum dicek untuk " + nama);
    }

    public String getLaboratorium() {
        return laboratorium;
    }
}