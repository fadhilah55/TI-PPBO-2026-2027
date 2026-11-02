public class Kendaraan {
    protected String merek;
    protected int kecepatanMaks;

    //Constructor berparameter
    public Kendaraan(String merek, int kecepatanMaks) {
        this.merek = merek;
        this.kecepatanMaks = kecepatanMaks;
    }
}

class Mobil extends Kendaraan {
    protected int jumlahPintu;

    public Mobil(String merek, int kecepatanMaks, int jumlahPintu) {
        super(merek, kecepatanMaks);
        this.jumlahPintu = jumlahPintu;
    }
    public void tampilkanInfo() {
        System.out.println("Merek Mobil      : " + merek);         // Mengakses langsung protected
        System.out.println("Kecepatan Maks   : " + kecepatanMaks + " km/jam"); // Mengakses langsung protected
        System.out.println("Jumlah Pintu     : " + jumlahPintu);
    }
}

class Motor extends Kendaraan{
    protected String jenisMotor;
    public Motor(String merek, int kecepatanMaks, String jenisMotor) {
        super(merek, kecepatanMaks);
        this.jenisMotor = jenisMotor;
    }

}

