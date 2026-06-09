package SistemReservasi;

import SistemKereta.*;

public class TermCetakStruk implements CetakStruk {
    @Override
    public void cetak(String namaPenumpang, Kereta kereta,
            String jenisKursi, int jumlah, int totalHarga, int sisaKursi) {
        System.out.println("Pemesanan berhasil!");
        System.out.println("Penumpang : " + namaPenumpang);
        System.out.println("Kereta    : " + kereta.getNama() + " (" + kereta.getRute() + ")");
        System.out.println("Jenis     : " + jenisKursi);
        System.out.println("Jumlah    : " + jumlah + " tiket");
        System.out.println("Total     : Rp" + totalHarga);
        System.out.println("Sisa kursi: " + sisaKursi);
    }
}
