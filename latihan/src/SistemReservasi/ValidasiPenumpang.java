package SistemReservasi;

import exception.DataPenumpangTidakValidException;

public interface ValidasiPenumpang {
    void validasi(String nik) throws DataPenumpangTidakValidException;
}