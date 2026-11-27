public class Laporan implements Cetak {
    private String judulLaporan;

    public Laporan(String judulLaporan) {
        this.judulLaporan = judulLaporan;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak dokumen Laporan: " + judulLaporan);
    }
}

class Struk implements Cetak {
    private String idTransaksi;

    public Struk(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    @Override
    public void cetak() {
        System.out.println("Mencetak lembar Struk belanja dengan ID: " + idTransaksi);
    }
}

class CetakDemo {
    public static void main(String[] args) {
        // Membuat array bertipe interface Cetak
        Cetak[] daftarCetak = {
                new Laporan("Keuangan Bulanan"),
                new Struk("TRX-9981"),
                new Laporan("Kehadiran Karyawan"),
                new Struk("TRX-9982")
        };

        // Memanggil method cetak() melalui satu perulangan (Polimorfisme Interface)
        for (Cetak c : daftarCetak) {
            c.cetak();
        }
    }
}