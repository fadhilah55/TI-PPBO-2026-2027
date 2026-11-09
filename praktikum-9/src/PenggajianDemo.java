public class PenggajianDemo {
    public static void main(String[] args) {
        Pegawai[] daftarPegawai = {
                new Manager("Budi" , "M001" , 3000000 , 1000000),
                new Staff("Siti" , "S001" , 2000000 , 500000),
                new Staff ( "Jeromy" , "S002" , 2000000 , 300000 ),
                new Direktur("Andi", "D001", 10000000, 5500000, 8000000),
        };

        double totalGaji = 0;
        for ( Pegawai pg : daftarPegawai ) {
            double gaji = pg . hitungGaji ();
            System . out . println ( pg . nama + ": " + gaji );
            totalGaji += gaji ;
        }
        System.out.println();
        System . out . println ( "Total gaji keseluruhan: " + totalGaji );
    }
}
