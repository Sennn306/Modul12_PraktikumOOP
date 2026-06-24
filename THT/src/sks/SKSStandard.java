package sks;

import domain.MataKuliah;
import matakuliah.MataKuliahMBKM;

public class SKSStandard implements KalkulatorSKS {

    public int hitungSKS(MataKuliah mataKuliah) {
        return mataKuliah.getSks();
    }

    public boolean supports(MataKuliah mataKuliah) {
        return !(mataKuliah instanceof MataKuliahMBKM);
    }
}