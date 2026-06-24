package domain;

public class Mahasiswa {
    private String nim;
    private String nama;
    private String email;
    private String jalurMasuk;
    private int semester;
    private double ipk;

    public Mahasiswa(String nim, String nama, String email,
            String jalurMasuk, int semester, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.email = email;
        this.jalurMasuk = jalurMasuk;
        this.semester = semester;
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }

    public String getJalurMasuk() {
        return jalurMasuk;
    }

    public int getSemester() {
        return semester;
    }

    public double getIpk() {
        return ipk;
    }
}