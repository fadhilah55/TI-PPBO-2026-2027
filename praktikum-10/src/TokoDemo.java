import java.util.Scanner;

public class TokoDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nominal belanja: Rp ");
        double nominalBelanja = scanner.nextDouble();
        System.out.println();

        // Array bertipe MetodePembayaran berisi minimal 4 objek campuran
        MetodePembayaran[] daftarMetode = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new KartuKredit()
        };

        double minTotalBersih = Double.MAX_VALUE;
        String metodeTermurah = "";

        // Satu perulangan untuk memproses pembayaran dan mengecek cashback/total bersih
        for (MetodePembayaran m : daftarMetode) {
            m.prosesPembayaran(nominalBelanja);

            double admin = m.hitungBiayaAdmin(nominalBelanja);
            double cashback = 0;

            // Menggunakan instanceof untuk mencetak cashback jika mengimplementasikan BisaCashback
            if (m instanceof BisaCashback) {
                cashback = ((BisaCashback) m).hitungCashback(nominalBelanja);
                System.out.println("Cashback          : Rp " + cashback);
            } else {
                System.out.println("Cashback          : Rp 0.0");
            }

            // Hitung total bersih = jumlah + biaya admin - cashback
            double totalBersih = nominalBelanja + admin - cashback;
            System.out.println("Total Bersih      : Rp " + totalBersih);
            System.out.println("----------------------------------------");

            // Mencari metode dengan total bersih paling kecil
            if (totalBersih < minTotalBersih) {
                minTotalBersih = totalBersih;
                metodeTermurah = m.namaMetode;
            }
        }

        // Menampilkan metode pembayaran dengan total bersih paling kecil
        System.out.println("\n== KESIMPULAN ==");
        System.out.println("Metode pembayaran dengan total bersih paling kecil adalah: " + metodeTermurah + " dengan total bersih Rp " + minTotalBersih);

        scanner.close();
    }
}