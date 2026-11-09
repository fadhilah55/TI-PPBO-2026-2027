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
        BangunDatar b1 = new BangunDatar();
        Lingkaran l1 = new Lingkaran(7); // radius = 7
        Persegi p1 = new Persegi(5);     // sisi = 5

        System.out.println("Luas Bangun Datar (default): " + b1.hitungLuas());
        System.out.println("Luas Lingkaran (r=7): " + l1.hitungLuas());
        System.out.println("Luas Persegi (s=5): " + p1.hitungLuas());
    }
}
