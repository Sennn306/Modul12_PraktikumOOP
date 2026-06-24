package domain;

public class KRS {
    private String idKRS;
    private Mahasiswa mahasiswa;
    private String semesterAktif;
    private ItemKRS[] daftarItem;
    private int jumlahItem;
    private int totalSks;

    public KRS(String idKRS, Mahasiswa mahasiswa, String semesterAktif) {
        this.idKRS = idKRS;
        this.mahasiswa = mahasiswa;
        this.semesterAktif = semesterAktif;
        this.daftarItem = new ItemKRS[20];
        this.jumlahItem = 0;
        this.totalSks = 0;
    }

    public void tambahItem(ItemKRS item) {
        if (jumlahItem < daftarItem.length) {
            daftarItem[jumlahItem] = item;
            jumlahItem++;
            totalSks += item.getMataKuliah().getSks();
        }
    }

    public String getIdKRS() {
        return idKRS;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public String getSemesterAktif() {
        return semesterAktif;
    }

    public ItemKRS[] getDaftarItem() {
        return daftarItem;
    }

    public int getJumlahItem() {
        return jumlahItem;
    }

    public int getTotalSks() {
        return totalSks;
    }
}