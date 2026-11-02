public class Main {
    public static void main(String[] args) {

        Hewan kucingKu = new Kucing("Budi");
        Hewan anjingKu = new Anjing("Lily");

        // Menguji atribut 'nama' dan method 'suara()' yang diwarisi
        System.out.println("Nama Kucing : " + kucingKu.nama);
        System.out.print("Suara Kucing: ");
        kucingKu.suara();

        System.out.println("\nNama Anjing : " + anjingKu.nama);
        System.out.print("Suara Anjing: ");
        anjingKu.suara();
    }
}
