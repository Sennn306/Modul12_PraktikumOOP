package sks;

import domain.MataKuliah;
import matakuliah.MataKuliahMBKM;

public class SKSMBKM implements KalkulatorSKS {

    public int hitungSKS(MataKuliah mataKuliah) {
        if (mataKuliah instanceof MataKuliahMBKM) {
            return ((MataKuliahMBKM) mataKuliah).getKonversiSKS();
        }
        return mataKuliah.getSks();
    }

    public boolean supports(MataKuliah mataKuliah) {
        return mataKuliah instanceof MataKuliahMBKM;
    }
}