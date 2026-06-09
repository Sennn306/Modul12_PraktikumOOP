package SistemKereta;

import java.util.*;

public class ManajemenKursi {
    private Map<String, KursiKereta> daftarKursi;

    public ManajemenKursi(int kapasitas) {
        daftarKursi = new HashMap<>();
        daftarKursi.put(JenisKursi.EKONOMI, new KursiEkonomi(kapasitas));
        daftarKursi.put(JenisKursi.BISNIS, new KursiBisnis(kapasitas));
    }

    public void kurangiKursi(String jenisKursi, int jumlah) {
        daftarKursi.get(jenisKursi).kurangi(jumlah);
    }

    public int getSisaKursi(String jenisKursi) {
        return daftarKursi.get(jenisKursi).getSisa();
    }
}