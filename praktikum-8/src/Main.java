public class Main {
    public static void main(String[] args) {
        // Membuat objek Mobil menggunakan constructor berparameter
        AkunPremium A1 = new AkunPremium("Dila", 5000000, 2000000);

        // Menampilkan hasil pakai Method "tampilkan Info"
        System.out.println(" Informasi Akun ");
        A1.cekLimit();

    }
}