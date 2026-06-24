package ukt;

import domain.Mahasiswa;

public class UKTKaryawan implements UKTJalur {

    public int hitungUKT(Mahasiswa mahasiswa) {
        return 200000 * 18;
    }

    public String getJalur() {
        return "KARYAWAN";
    }
}