class Kendaraan {
    protected String merek;
    protected int kecepatanMaks;
}

class Mobil extends Kendaraan {
    protected int jumlahPintu;
}

class Motor extends Kendaraan {
    protected String jenisMotor; // Contoh: 'Matic' / 'Manual'
}
