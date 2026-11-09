class Manager extends Pegawai {
    private double tunjanganJabatan;

    //constructor manager
    public Manager(String nama, String nip, double gajiPokok, double tunjanganJabatan) {
        super(nama, nip, gajiPokok);
        this.tunjanganJabatan = tunjanganJabatan;
    }

    @Override
    public double hitungGaji(){
        return gajiPokok + tunjanganJabatan;
    }

    public void tampilkanRingkasan () {
        System . out . println ( "Manager: " + nama); // ERROR jika private
    }

    //Getter biasa
    public double getTunjanganJabatan() {
        return tunjanganJabatan;

    }

}
