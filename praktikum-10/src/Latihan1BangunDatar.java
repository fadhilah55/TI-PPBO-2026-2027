//  class BangunDatar
public abstract class Latihan1BangunDatar {
    protected String namaBangun;

    public Latihan1BangunDatar(String namaBangun) {
        this.namaBangun = namaBangun;
    }

    // Abstract method luas dan keliling
    public abstract double hitungLuas();
    public abstract double hitungKeliling();
}

// Subclass Lingkaran
class LingkaranA extends Latihan1BangunDatar {
    private double radius;

    public LingkaranA(String namaBangun, double radius) {
        super(namaBangun);
        this.radius = radius;
    }

    @Override
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }

    @Override
    public double hitungKeliling() {
        return 2 * Math.PI * radius;
    }
}

// Subclass Persegi
class PersegiA extends Latihan1BangunDatar {
    private double sisi;

    public PersegiA(String namaBangun, double sisi) {
        super(namaBangun);
        this.sisi = sisi;
    }

    @Override
    public double hitungLuas() {
        return sisi * sisi;
    }

    @Override
    public double hitungKeliling() {
        return 4 * sisi;
    }
}

// Subclass PersegiPanjang
class PersegiPanjangA extends Latihan1BangunDatar {
    private double panjang, lebar;

    public PersegiPanjangA(String namaBangun, double panjang, double lebar) {
        super(namaBangun);
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double hitungLuas() {
        return panjang * lebar;
    }

    @Override
    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }
}

// Kelas Main untuk Pengujian
class Main {
    public static void main(String[] args) {
        // PERCOBAAN: Membuat object langsung dari abstract class (Akan Error)
        // Latihan1BangunDatar bError = new Latihan1BangunDatar("Test"); -> PESAN ERROR: "Latihan1BangunDatar is abstract; cannot be instantiated"

        Latihan1BangunDatar[] daftar = {
                new LingkaranA("Lingkaran 1", 7),
                new PersegiA("Persegi 1", 5),
                new PersegiPanjangA("Persegi Panjang 1", 6, 4)
        };

        for (Latihan1BangunDatar b : daftar) {
            System.out.println("Nama: " + b.namaBangun);
            System.out.println("Luas: " + b.hitungLuas());
            System.out.println("Keliling: " + b.hitungKeliling());
            System.out.println("-------------------");
        }
    }
}