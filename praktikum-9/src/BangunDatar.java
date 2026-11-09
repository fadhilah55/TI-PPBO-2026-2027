// a.superclass bangun datar
class BangunDatar {
    protected String namaBangun;

    public BangunDatar(String namaBangun){
      this.namaBangun = namaBangun;
    }

    public double  hitungLuas(){
          return 0;
    }
    public double  hitungKeliling(){
        return 0;
    }

    // c. method tampilkan info dalam superclass
    public void tampilkanInfo() {
        System.out.println("Nama Bangun : " + namaBangun);
        System.out.println("Luas        : " + hitungLuas());
        System.out.println("Keliling    : " + hitungKeliling());
    }
}

// b buat sub-sub class
//subcllass lingkaran
class Lingkaran extends BangunDatar{
   private double radius;

    public Lingkaran(String namaBangun, double radius) {
        super(namaBangun);
        this.radius= radius;
    }

    @Override
        public double hitungLuas() {
        return Math.PI * radius * radius;
    }
    @Override
        public double hitungKeliling() {
        return  2 * Math.PI * radius;
    }
}

// Subclass Persegi
class Persegi extends BangunDatar {
    private double sisi;

    public Persegi(String namaBangun, double sisi) {
        super(namaBangun);
        this.sisi= sisi;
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

//class persegi panjang
class PersegiPanjang extends BangunDatar {
    private double panjang;
    private double lebar;

    public PersegiPanjang(String namaBangun, double panjang, double lebar) {
        super(namaBangun);
        this.panjang= panjang;
        this.lebar = lebar;
    }

    @Override
        public double hitungLuas(){
        return panjang * lebar;
    }
    @Override
       public double hitungKeliling(){
       return 2 * (panjang + lebar);
    }
}



class MainBangunDatar {
    public static void main(String[] args) {
        // Membuat array
        BangunDatar[] daftarBangun = {
             new Lingkaran("Lingkaran A", 10),
             new Lingkaran("Lingkaran B ", 8),
             new Persegi("Persegi A", 5),
             new Persegi("Persegi B", 7),
             new PersegiPanjang("Persegi Panjang A ", 5, 3),
             new PersegiPanjang("Persegi Pajang B", 14, 2)
        };
        double totalLuas = 0;
        double luasTerbesar = 0;
        String namaTerbesar = "";

        System.out.println("      INFORMASI KUMPULAN BANGUN DATAR ");

        // Perulangan
        for (BangunDatar b : daftarBangun) {
            b.tampilkanInfo();
            double luasCurrent = b.hitungLuas();
            totalLuas += luasCurrent;
            if (luasCurrent > luasTerbesar) {
                luasTerbesar = luasCurrent;
                namaTerbesar = b.namaBangun;
            }
            System.out.println("----------------------------------------");
        }
        System.out.println();
        System.out.println("Total Luas Seluruh Bangun : " + totalLuas);
        System.out.println("Bangun dengan Luas Terbesar : " + namaTerbesar + " (Luas: " + luasTerbesar + ")");
    }
}