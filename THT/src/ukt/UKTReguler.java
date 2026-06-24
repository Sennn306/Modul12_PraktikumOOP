package ukt;

import domain.Mahasiswa;

public class UKTReguler implements UKTJalur {

    public int hitungUKT(Mahasiswa mahasiswa) {
        return 150000 * 24;
    }

    public String getJalur() {
        return "REGULER";
    }
}