public class Main {
    public static void main(String[] args) {
        // Membuat objek Mobil menggunakan constructor berparameter
        Mobil mobilKu = new Mobil("Toyota Avanza", 180, 4);

        // Membuat objek Motor menggunakan constructor berparameter
        Motor motorKu = new Motor("Honda Vario", 110, "Matic");

        // Menampilkan hasil
        System.out.println(" DATA MOBIL ");
        System.out.println("Merek       : " + mobilKu.merek);
        System.out.println("Kecepatan   : " + mobilKu.kecepatanMaks + " km/jam");
        System.out.println("Jumlah Pintu: " + mobilKu.jumlahPintu);

        System.out.println("\n DATA MOTOR ");
        System.out.println("Merek       : " + motorKu.merek);
        System.out.println("Kecepatan   : " + motorKu.kecepatanMaks + " km/jam");
        System.out.println("Jenis Motor : " + motorKu.jenisMotor);
    }
}