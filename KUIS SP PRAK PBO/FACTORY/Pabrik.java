package FACTORY;

import MODEL.*;

public class Pabrik {

    public static Motor Buat_Daftar_Kendaraan (String Nomor_Polisi, String Model) {
        return new Motor(Nomor_Polisi, Model);
    }
        public static Mobil Buat_Daftar_Kendaraan (String Nomor_Polisi, String Model, String Kapasitas, String Jenis_BB) {
        return new Mobil(Nomor_Polisi, Model, Kapasitas, Jenis_BB);
    }
        public static Helikopter Buat_Daftar_Kendaraan (String Penggunaan, String Panjang, String Kapasitas, String Jenis) {
        return new Helikopter(Penggunaan, Panjang, Kapasitas, Jenis);
    }
        public static Kapal Buat_Daftar_Kendaraan (String Nomor_Polisi, String Model) {
        return new Kapal(Nomor_Polisi, Model);
    }
}