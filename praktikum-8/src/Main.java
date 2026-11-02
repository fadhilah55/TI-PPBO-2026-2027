public class Main {
    public static void main(String[] args) {
        // Membuat objek Mobil
        Mobil mobilSaya = new Mobil();
        mobilSaya.merek = "Toyota";
        mobilSaya.kecepatanMaks = 180;
        mobilSaya.jumlahPintu = 4;

        // Membuat objek Motor
        Motor motorSaya = new Motor();
        motorSaya.merek = "Honda";
        motorSaya.kecepatanMaks = 120;
        motorSaya.jenisMotor = "Matic";

        // Menampilkan informasi Mobil
        System.out.println("INFORMASI MOBIL ");
        System.out.println("Merek          : " + mobilSaya.merek);
        System.out.println("Kecepatan Maks : " + mobilSaya.kecepatanMaks + " km/jam");
        System.out.println("Jumlah Pintu   : " + mobilSaya.jumlahPintu);

        System.out.println("\n INFORMASI MOTOR ");
        System.out.println("Merek          : " + motorSaya.merek);
        System.out.println("Kecepatan Maks : " + motorSaya.kecepatanMaks + " km/jam");
        System.out.println("Jenis Motor    : " + motorSaya.jenisMotor);
    }
}