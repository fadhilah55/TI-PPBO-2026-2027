public class Hewan {
    protected String nama;

    public Hewan(String nama){
        this.nama = nama;
    }

    public void bersuara () {
        System . out . println ( nama + " mengeluarkan suara..." );

    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara(){
        System.out.println(nama + ":Meow!");
    }

}

class Bebek extends Hewan
implements BisaTerbang , BisaBerenang {

    public Bebek ( String nama) {
    super ( nama);
   }

    @Override
    public void bersuara () {
    System . out . println ( nama + ": Kwek kwek!" );
    }

    @Override
    public void terbang () {
        System . out . println ( nama + " terbang rendah" );
    }

    @Override
    public void berenang () {
        System . out . println ( nama + " berenang di kolam" );
    }
 }

class Elang extends Hewan implements BisaTerbang {
public Elang ( String nama) {
        super ( nama);
}

        @Override
    public void bersuara () {
        System . out . println ( nama + ": Kriiik!" );
        }

        @Override
    public void terbang () {
         System . out . println ( nama + " terbang tinggi di angkasa" );
        }
}
