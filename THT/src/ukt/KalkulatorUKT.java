package ukt;

import domain.Mahasiswa;

public class KalkulatorUKT {
    private UKTJalur[] jalurs;
    private int jumlahJalur;

    public KalkulatorUKT() {
        this.jalurs = new UKTJalur[20];
        this.jumlahJalur = 0;
    }

    public void registerJalur(UKTJalur jalur) {
        if (jumlahJalur < jalurs.length) {
            jalurs[jumlahJalur] = jalur;
            jumlahJalur++;
        }
    }

    public int hitung(Mahasiswa mahasiswa) {
        for (int i = 0; i < jumlahJalur; i++) {
            if (jalurs[i].getJalur().equals(mahasiswa.getJalurMasuk())) {
                return jalurs[i].hitungUKT(mahasiswa);
            }
        }
        throw new IllegalArgumentException(
                "Tidak ada perhitungan untuk jalur: " + mahasiswa.getJalurMasuk());
    }
}