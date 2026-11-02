public class Main {
    public static void main(String[] args) {

        Staff S1 = new Staff("jennie", "10110029345", 7000000, 1500000);
        Staff S2 = new Staff("Selena", "11335098745", 9000000, 2500000);

        System.out.println(" Informasi Staff 1 ");
        S1.tampilkanData();
        System.out.println("Tunjangan Kinerja : " + S1.getTunjanganKinerja());

        System.out.println();
        System.out.println(" Informasi Staff 2 ");
        S2.tampilkanData();
        System.out.println("Tunjangan kinerja : " + S2.getTunjanganKinerja());
    }
}