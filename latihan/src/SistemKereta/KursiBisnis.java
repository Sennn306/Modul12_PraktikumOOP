package SistemKereta;

public class KursiBisnis implements KursiKereta {
    private int sisa;

    public KursiBisnis(int kapasitas) {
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
