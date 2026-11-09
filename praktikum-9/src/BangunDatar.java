// superclass bangun datar
class BangunDatar {
    public double  hitungLuas(){
          return 0;
    }
}

//subcllass lingkaran
class Lingkaran extends BangunDatar{
   private double radius;

    public Lingkaran(double radius) {
        this.radius = radius;
    }

    @Override
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }
}

// Subclass Persegi
class Persegi extends BangunDatar {
    private double sisi;

    public Persegi(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double hitungLuas() {
        return sisi * sisi;
    }
}



class Main {
    public static void main(String[] args) {
        // Membuat array bertipe BangunDatar berisi objek Lingkaran dan Persegi
        BangunDatar[] daftarBangun = new BangunDatar[4];
        daftarBangun[0] = new Lingkaran(7);   // Luas: ~153.94
        daftarBangun[1] = new Persegi(5);     // Luas: 25.0
        daftarBangun[2] = new Lingkaran(10);  // Luas: ~314.16
        daftarBangun[3] = new Persegi(4);     // Luas: 16.0

        double totalLuas = 0;

        // Perulangan tunggal yang memanfaatkan dynamic binding (polimorfisme)
        for (BangunDatar b : daftarBangun) {
            double luas = b.hitungLuas(); // Panggilan method disesuaikan secara dinamis saat runtime
            totalLuas += luas;
            System.out.println("Luas " + b.getClass().getSimpleName() + ": " + luas);
        }

        System.out.println("----------------------------------------");
        System.out.println("TOTAL luas seluruh bangun: " + totalLuas);
    }
}