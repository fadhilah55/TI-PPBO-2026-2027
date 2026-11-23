public abstract class BangunDatar {
    protected String namaBangun ;

    public BangunDatar ( String namaBangun ) {
        this . namaBangun = namaBangun ;
    }

    // abstract method: tanpa isi, wajib diisi subclass
    public abstract double hitungLuas ();
    public abstract double hitungKeliling ();

    // method biasa: berisi kode, diwarisi apa adanya
    public void tampilkanInfo () {
        System . out . println ( "Bangun : " + namaBangun );
        System . out . println ( "Luas : " + hitungLuas ());
        System . out . println ( "Keliling: " + hitungKeliling ());
    }
}

class Persegi extends BangunDatar {
    private double sisi;

    public Persegi(double sisi){
        super ( "Persegi" );
        this.sisi = sisi;
    }
    @Override
    public double hitungLuas () {
        return sisi * sisi ;
    }
    @Override
    public double hitungKeliling () {
        return 4 * sisi;
    }
}

class PersegiPanjang extends BangunDatar {
    private double panjang ;
    private double lebar ;

    public PersegiPanjang ( double panjang , double lebar ) {
        super ( "Persegi Panjang" );
        this . panjang = panjang ;
        this . lebar = lebar ;
    }

    @Override
    public double hitungLuas () {
        return panjang * lebar ;
    }

    @Override
    public double hitungKeliling () {
        return 2 * ( panjang + lebar );
    }
}

class BangunDemo {
    public static void main ( String [] args ) {
        BangunDatar [] daftar = {
                new Persegi ( 5),
                new PersegiPanjang ( 6, 4),
        };

        for ( BangunDatar b : daftar ) {
            b. tampilkanInfo ();
            System . out . println ( " --- " );
        }
    }
}

