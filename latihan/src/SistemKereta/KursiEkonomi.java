package SistemKereta;

public class KursiEkonomi implements KursiKereta {
    private int sisa;

    public KursiEkonomi(int kapasitas) {
        this.sisa = kapasitas;
    }

    @Override
    public void kurangi(int jumlah) {
        sisa -= jumlah;
    }

    @Override
    public int getSisa() {
        return sisa;
    }
}
