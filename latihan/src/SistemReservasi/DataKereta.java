package SistemReservasi;

import java.util.*;

import SistemKereta.Kereta;
import SistemKereta.ManajemenKursi;

public interface DataKereta {
    Kereta cariKereta(String kodeKereta);

    ManajemenKursi cariManajemenKursi(String kodeKereta);

    Map<String, Kereta> getDaftarKereta();
}
