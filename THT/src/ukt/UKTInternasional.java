package ukt;

import domain.Mahasiswa;

public class UKTInternasional implements UKTJalur {

    public int hitungUKT(Mahasiswa mahasiswa) {
        return 500000 * 24;
    }

    public String getJalur() {
        return "INTERNASIONAL";
    }
}