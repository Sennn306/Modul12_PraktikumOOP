package krs;

import domain.ItemKRS;
import domain.KRS;
import domain.Mahasiswa;
import domain.MataKuliah;
import pdf.KRSReport;
import sks.SKSContext;
import ukt.KalkulatorUKT;

public class KRSServiceImpl implements KRSService {
    private KalkulatorUKT kalkulatorUKT;
    private SKSContext sksContext;
    private KRSReport krsReport;
    private KRSRepository krsRepository;

    public KRSServiceImpl(KalkulatorUKT kalkulatorUKT,
            SKSContext sksContext,
            KRSReport krsReport,
            KRSRepository krsRepository) {
        this.kalkulatorUKT = kalkulatorUKT;
        this.sksContext = sksContext;
        this.krsReport = krsReport;
        this.krsRepository = krsRepository;
    }

    public KRS buatKRS(Mahasiswa mahasiswa, String semester) {
        String idKRS = "KRS-" + mahasiswa.getNim() + "-" + semester;
        return new KRS(idKRS, mahasiswa, semester);
    }

    public void tambahMataKuliah(KRS krs, MataKuliah mataKuliah,
            String kelas, String dosen) {
        int sksMataKuliah = sksContext.hitung(mataKuliah);
        if (krs.getTotalSks() + sksMataKuliah > 24) {
            System.out.println("Melebihi batas SKS");
            return;
        }
        krs.tambahItem(new ItemKRS(mataKuliah, kelas, dosen));
    }

    public void simpanKRS(KRS krs) {
        int ukt = kalkulatorUKT.hitung(krs.getMahasiswa());
        krsRepository.save(krs);
        krsReport.generate(krs, ukt);
    }
}