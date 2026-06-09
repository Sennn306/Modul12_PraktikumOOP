package SistemReservasi;

import java.util.*;
import SistemKereta.*;

public class SimpanDataKereta implements DataKereta {
    private Map<String, Kereta> daftarKereta;
    private Map<String, ManajemenKursi> daftarKursi; // terpisah

    public SimpanDataKereta() {
        daftarKereta = new HashMap<>();
        daftarKursi = new HashMap<>();

        daftarKereta.put("K01", new Kereta("K01", "Argo Bromo", "JKT - SBY"));
        daftarKursi.put("K01", new ManajemenKursi(50));

        daftarKereta.put("K02", new Kereta("K02", "Parahyangan", "JKT - BDG"));
        daftarKursi.put("K02", new ManajemenKursi(15));

        daftarKereta.put("K03", new Kereta("K03", "Bali Express", "JKT - DEN"));
        daftarKursi.put("K03", new ManajemenKursi(30));
    }

    @Override
    public Kereta cariKereta(String kodeKereta) {
        return daftarKereta.get(kodeKereta);
    }

    @Override
    public ManajemenKursi cariManajemenKursi(String kodeKereta) {
        return daftarKursi.get(kodeKereta);
    }

    @Override
    public Map<String, Kereta> getDaftarKereta() {
        return daftarKereta;
    }
}
