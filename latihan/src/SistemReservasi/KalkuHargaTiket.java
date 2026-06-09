package SistemReservasi;

import SistemKereta.JenisKursi;
import SistemKereta.HargaKursi;

public class KalkuHargaTiket implements KalkuHarga {
    @Override
    public int hitung(String jenisKursi, int jumlahTiket) {
        int harga = jenisKursi.equals(JenisKursi.EKONOMI)
                ? HargaKursi.HARGA_EKONOMI
                : HargaKursi.HARGA_BISNIS;
        return jumlahTiket * harga;
    }
}
