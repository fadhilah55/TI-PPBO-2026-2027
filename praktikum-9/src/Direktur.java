class Direktur extends Manager {
    public double tunjanganSaham;

    public Direktur(String nama, String nip, double gajiPokok, double tunjanganJabatan, double tunjanganSaham) {
        super(nama, nip, gajiPokok, tunjanganJabatan);
        this.tunjanganSaham = tunjanganSaham;
    }

    @Override
    public double hitungGaji() {
        // Memanggil hitungGaji() milik Manager menggunakan super, lalu ditambah tunjanganSaham
        return super.hitungGaji() + this.tunjanganSaham;
    }
}

// Kelas Main
class MainDirektur {
    public static void main(String[] args) {
        // Membuat array atau objek untuk menguji
        Direktur d1 = new Direktur("Andi", "11893345", 10000000, 5500000, 8000000);
        System.out.println();

        System.out.println("=== INFORMASI DIREKTUR ===");
        System.out.println("Nama               : " + d1.nama); // Pastikan method getter tersedia di class Pegawai/Manager
        System.out.println("NIP                : " + d1.nip);
        System.out.println("Gaji pokok         : Rp " + d1.gajiPokok);
        System.out.println("Tunjangan Jabatan  : Rp " + d1.getTunjanganJabatan());
        System.out.println("Tunjangan Saham    : Rp " + d1.tunjanganSaham);


        System.out.println();
        // dynamic binding
        System.out.println("Total Gaji Direktur: " + d1.hitungGaji());
    }
}
