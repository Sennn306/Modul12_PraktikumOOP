package SistemReservasi;

import java.util.*;
import exception.*;
import SistemKereta.*;

public class SysReserve {
    private DataKereta dataKereta;
    private ValidasiPenumpang validasi;
    private KalkuHarga kalkuHarga;
    private CetakStruk cetakStruk;

    public SysReserve(DataKereta dataKereta,
            ValidasiPenumpang validasi,
            KalkuHarga kalkuHarga,
            CetakStruk cetakStruk) {
        this.dataKereta = dataKereta;
        this.validasi = validasi;
        this.kalkuHarga = kalkuHarga;
        this.cetakStruk = cetakStruk;
    }

    public Map<String, Kereta> getDaftarKereta() {
        return dataKereta.getDaftarKereta();
    }

    public void pesanTiket(String kodeKereta, String nik, String namaPenumpang,
            int jumlahTiket, String jenisKursi)
            throws RuteTidakDitemukanException, TiketHabisException {

        validasi.validasi(nik);

        Kereta kereta = dataKereta.cariKereta(kodeKereta);
        if (kereta == null)
            throw new RuteTidakDitemukanException(
                    "Kode kereta '" + kodeKereta + "' tidak ditemukan.");

        ManajemenKursi manajemen = dataKereta.cariManajemenKursi(kodeKereta);

        if (jumlahTiket > manajemen.getSisaKursi(jenisKursi))
            throw new TiketHabisException(
                    "Tiket tidak mencukupi!",
                    new InfoKereta(kereta.getNama(), manajemen.getSisaKursi(jenisKursi)));

        manajemen.kurangiKursi(jenisKursi, jumlahTiket);
        int totalHarga = kalkuHarga.hitung(jenisKursi, jumlahTiket);
        cetakStruk.cetak(namaPenumpang, kereta, jenisKursi,
                jumlahTiket, totalHarga, manajemen.getSisaKursi(jenisKursi));
    }
}