 class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    //Method
    public void suara() {
        System.out.println(".....");
    }

}
    //1. Subclass Kucing
     class Kucing extends Hewan{
        public Kucing(String nama){
            super(nama);
        }
    }

    //2. Subclass Anjing
     class Anjing extends Hewan{
        public Anjing(String nama){
            super(nama);
        }
    }
