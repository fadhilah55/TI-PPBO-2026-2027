public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    // Abstract method untuk menghitung biaya admin
    public abstract double hitungBiayaAdmin(double jumlah);

    // Method biasa untuk memproses pembayaran
    public void prosesPembayaran(double jumlah) {
        double admin = hitungBiayaAdmin(jumlah);
        double total = jumlah + admin;

        System.out.println("Metode Pembayaran : " + namaMetode);
        System.out.println("Jumlah Belanja    : Rp " + jumlah);
        System.out.println("Biaya Admin       : Rp " + admin);
        System.out.println("Total Harus Bayar : Rp " + total);
    }
}

class Tunai extends MetodePembayaran {
    public Tunai() {
        super("Tunai");
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 0; // Biaya admin 0
    }
}

 class KartuKredit extends MetodePembayaran implements BisaCashback {
    public KartuKredit() {
        super("Kartu Kredit");
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return jumlah * 0.02; // Biaya admin 2%
    }

    @Override
    public double hitungCashback(double jumlah) {
        return jumlah * 0.01; // Cashback 1%
    }
}

 class EWallet extends MetodePembayaran implements BisaCashback {
    public EWallet() {
        super("E-Wallet");
    }

    @Override
    public double hitungBiayaAdmin(double jumlah) {
        return 1000; // Biaya admin tetap 1000
    }

    @Override
    public double hitungCashback(double jumlah) {
        double cashback = jumlah * 0.05; // 5% dari jumlah
        if (cashback > 20000) {
            return 20000; // Maksimal cashback 20000
        }
        return cashback;
    }
}

