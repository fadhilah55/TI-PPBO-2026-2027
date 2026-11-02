public class Main {
    public static void main(String[] args) {

        Manager M1 = new Manager("Jungwon", "1128934768", 35000000, 18000000 );
        Staff S1 = new Staff("jennie", "10110029345", 10000000, 500000);
        Direktur D1 = new Direktur("Jay", "12094763274", 50000000,25000000,35000000);

        System.out.println(" Informasi Manager ");
        M1.tampilkanData();
        M1.tampilkanRingkasan();
        System.out.println("Tunjangan Jabatan : " + M1.getTunjanganJabatan());

        System.out.println();
        System.out.println(" Informasi Staff ");
        S1.tampilkanData();
        System.out.println("Tunjangan kinerja : " + S1.getTunjanganKinerja());

        System.out.println();
        System.out.println(" Informasi Direktur ");
        D1.tampilkanData();
        System.out.println("Tunjangan Jabatan : " + D1.getTunjanganJabatan());
        System.out.println("Tunjangan Saham : " + D1.getTunjanganSaham());
    }
}