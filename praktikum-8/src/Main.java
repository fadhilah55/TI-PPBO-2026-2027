public class Main {
    public static void main(String[] args) {

        Direktur D1 = new Direktur("jennie", "10110029345", 7000000, 1500000, 2000000);
        Direktur D2 = new Direktur("Selena", "11335098745", 9000000, 2500000, 4000000);

        System.out.println(" Informasi Direktur 1 ");
        D1.tampilkanData();
        System.out.println("Tunjangan Jabatan : " + D1.getTunjanganJabatan());
        System.out.println("Tunjangan Saham   : " + D1.getTunjanganSaham());

        System.out.println();
        System.out.println(" Informasi Direktur 2 ");
        D1.tampilkanData();
        System.out.println("Tunjangan Jabatan : " + D2.getTunjanganJabatan());
        System.out.println("Tunjangan Saham   : " + D2.getTunjanganSaham());
    }
}