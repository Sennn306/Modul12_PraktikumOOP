package krs;

import domain.KRS;
import domain.Mahasiswa;
import domain.MataKuliah;

public interface KRSService {
    KRS buatKRS(Mahasiswa mahasiswa, String semester);

    void tambahMataKuliah(KRS krs, MataKuliah mataKuliah, String kelas, String dosen);

    void simpanKRS(KRS krs);
}