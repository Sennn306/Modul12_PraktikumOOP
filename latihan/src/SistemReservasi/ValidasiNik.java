package SistemReservasi;

import exception.DataPenumpangTidakValidException;

public class ValidasiNik implements ValidasiPenumpang {
    @Override
    public void validasi(String nik) throws DataPenumpangTidakValidException {
        if (nik.length() != 16)
            throw new DataPenumpangTidakValidException(
                    "NIK tidak valid! Panjang NIK harus tepat 16 karakter.");
        for (char c : nik.toCharArray())
            if (!Character.isDigit(c))
                throw new DataPenumpangTidakValidException(
                        "NIK tidak valid! NIK tidak boleh mengandung huruf.");
    }
}