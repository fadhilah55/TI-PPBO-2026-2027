public class Pegawai {
    protected String nama;
    protected String nip;
    protected double gajiPokok;

    public Pegawai ( String nama, String nip , double gajiPokok ){
        this.nama = nama;
        this.nip = nip;

        if (gajiPokok < 0) {
            this.gajiPokok = 0; // Jika negatif, set jadi 0
            System.out.println("Peringatan: Gaji pokok tidak boleh negatif! Gaji diset menjadi 0.");
        } else {
            this.gajiPokok = gajiPokok; // Jika normal/positif, simpan nilainya
        }
    }

    // menambahkan method
    public  double hitungGaji() {
        return gajiPokok;
    }

    public void tampilkanData () {
        System.out.println("Nama: " + nama);
        System.out.println("Nip: " + nip);
        System.out.println("Gaji Pokok: " + gajiPokok);
    }
}
