package sks;

import domain.MataKuliah;

public interface KalkulatorSKS {
    int hitungSKS(MataKuliah mataKuliah);

    boolean supports(MataKuliah mataKuliah);
}