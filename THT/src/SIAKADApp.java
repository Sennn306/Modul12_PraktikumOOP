
import database.*;
import domain.*;
import krs.*;
import matakuliah.*;
import pdf.*;
import sks.*;
import ukt.*;

public class SIAKADApp {

    public static void main(String[] args) {
        DatabaseConnection dbConnection = new NoSQLConnection(
                "nosql.cloud.example.com", "ap-southeast-1");
        dbConnection.connect();

        KalkulatorUKT kalkulatorUKT = new KalkulatorUKT();
        kalkulatorUKT.registerJalur(new UKTReguler());
        kalkulatorUKT.registerJalur(new UKTKaryawan());
        kalkulatorUKT.registerJalur(new UKTInternasional());
        kalkulatorUKT.registerJalur(new UKTBidikmisi());

        SKSContext sksContext = new SKSContext();
        sksContext.registerKalkulator(new SKSStandard());
        sksContext.registerKalkulator(new SKSMBKM());

        PDFGenerator pdfGenerator = new PDFGeneratorImpl();
        KRSReport krsReport = new KRSReportImpl(pdfGenerator);

        KRSRepository krsRepository = new KRSRepositoryImpl(dbConnection);

        KRSService krsService = new KRSServiceImpl(
                kalkulatorUKT,
                sksContext,
                krsReport,
                krsRepository);

        Mahasiswa mahasiswa = new Mahasiswa(
                "20230001", "Budi Santoso", "budi@example.com",
                "REGULER", 3, 3.5);

        KRS krs = krsService.buatKRS(mahasiswa, "2024/2025-Ganjil");

        MataKuliahTeori matkulTeori = new MataKuliahTeori(
                "TI101", "Pemrograman Java", 3, "Belajar Java OOP",
                "OOP, SOLID", "Kuliah");

        MataKuliahPraktikum matkulPraktikum = new MataKuliahPraktikum(
                "TI102", "Praktikum Java", 1, "Praktik Java",
                "Lab A");

        MataKuliahMBKM matkulMBKM = new MataKuliahMBKM(
                "MB101", "Magang Industri", 6, "Magang di perusahaan",
                "PT Teknologi", "Magang", 20);

        krsService.tambahMataKuliah(krs, matkulTeori, "A", "Dr. Andi");
        krsService.tambahMataKuliah(krs, matkulPraktikum, "A", "Dr. Andi");
        krsService.tambahMataKuliah(krs, matkulMBKM, "-", "Dosen MBKM");

        krsService.simpanKRS(krs);

        dbConnection.disconnect();
    }

    static class PDFGeneratorImpl implements PDFGenerator {
        private String content;

        public void setContent(String content) {
            this.content = content;
        }

        public String[] generate() {
            String[] lines = new String[1];
            lines[0] = content;
            return lines;
        }
    }
}