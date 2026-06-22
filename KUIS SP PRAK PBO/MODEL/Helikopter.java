package MODEL;

import ENUM.Jenis_Kendaraan;

public abstract class Helikopter extends Daftar_Kendaraan {

    private final String Penggunaan;
    private final String Kapasitas;

    public Helikopter (String Penggunaan, String Panjang, String Kapasitas, String Jenis){
        super(Jenis_Kendaraan.HELIKOPTER);
        this.Penggunaan = Penggunaan;
        this.Kapasitas = Kapasitas;
    }

    public String Get_Penggunaan(){
        return Penggunaan;
    }

    public String Get_Kapasitas(){
        return Kapasitas;
    }
    @Override
    public String Get_Data_Kendaraan(){
        return Penggunaan + Kapasitas;
    }
}
