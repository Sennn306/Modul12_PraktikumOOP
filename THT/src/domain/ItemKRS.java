package domain;

public class ItemKRS {
    private MataKuliah mataKuliah;
    private String kelas;
    private String dosen;

    public ItemKRS(MataKuliah mataKuliah, String kelas, String dosen) {
        this.mataKuliah = mataKuliah;
        this.kelas = kelas;
        this.dosen = dosen;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public String getKelas() {
        return kelas;
    }

    public String getDosen() {
        return dosen;
    }
}