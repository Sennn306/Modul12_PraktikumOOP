package ukt;

import domain.Mahasiswa;

public class UKTMBKM implements UKTJalur {

    public int hitungUKT(Mahasiswa mahasiswa) {
        int biayaPerSks = 100000;
        int sksNormal = 20;
        return biayaPerSks * sksNormal;
    }

    public String getJalur() {
        return "MBKM";
    }
}