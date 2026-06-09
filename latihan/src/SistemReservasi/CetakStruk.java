package SistemReservasi;

import SistemKereta.Kereta;

public interface CetakStruk {
    void cetak(String namaPenumpang, Kereta kereta,
            String jenisKursi, int jumlah, int totalHarga, int sisaKursi);
}
