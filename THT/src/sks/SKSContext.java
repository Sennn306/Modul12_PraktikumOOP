package sks;

import domain.MataKuliah;

public class SKSContext {
    private KalkulatorSKS[] kalkulators;
    private int jumlahKalkulator;

    public SKSContext() {
        this.kalkulators = new KalkulatorSKS[10];
        this.jumlahKalkulator = 0;
    }

    public void registerKalkulator(KalkulatorSKS kalkulator) {
        if (jumlahKalkulator < kalkulators.length) {
            kalkulators[jumlahKalkulator] = kalkulator;
            jumlahKalkulator++;
        }
    }

    public int hitung(MataKuliah mataKuliah) {
        for (int i = 0; i < jumlahKalkulator; i++) {
            if (kalkulators[i].supports(mataKuliah)) {
                return kalkulators[i].hitungSKS(mataKuliah);
            }
        }
        return mataKuliah.getSks();
    }
}