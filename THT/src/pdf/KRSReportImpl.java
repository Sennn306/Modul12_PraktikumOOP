package pdf;

import domain.KRS;
import domain.ItemKRS;

public class KRSReportImpl implements KRSReport {
    private PDFGenerator pdfGenerator;

    public KRSReportImpl(PDFGenerator pdfGenerator) {
        this.pdfGenerator = pdfGenerator;
    }

    public void generate(KRS krs, int ukt) {
        System.out.println("=== KARTU RENCANA STUDI ===");
        System.out.println();
        System.out.println("NIM: " + krs.getMahasiswa().getNim());
        System.out.println("Nama: " + krs.getMahasiswa().getNama());
        System.out.println("Semester: " + krs.getSemesterAktif());
        System.out.println("Total SKS: " + krs.getTotalSks());
        System.out.println("UKT: Rp " + ukt);
        System.out.println();
        System.out.println("Daftar Mata Kuliah:");

        for (int i = 0; i < krs.getJumlahItem(); i++) {
            ItemKRS item = krs.getDaftarItem()[i];
            System.out.print("- " + item.getMataKuliah().getKode());
            System.out.print(" " + item.getMataKuliah().getNama());
            System.out.print(" (" + item.getMataKuliah().getSks() + " SKS)");
            System.out.print(" - Kelas: " + item.getKelas());
            System.out.println(" - Dosen: " + item.getDosen());
        }

        String content = "KRS PDF Content";
        pdfGenerator.setContent(content);
        String[] pdfLines = pdfGenerator.generate();

        System.out.println("PDF KRS berhasil digenerate (" + pdfLines.length + " baris)");
    }
}