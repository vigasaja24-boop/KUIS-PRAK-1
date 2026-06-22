package MODEL;

import ENUM.Jenis_Kendaraan;

public abstract class Kapal extends Daftar_Kendaraan {

    private final String Lebar;
    private final String Panjang;
    private final String Kapasitas;
    private final String Jenis; 

    public Kapal (String Lebar, String Panjang, String Kapasitas, String Jenis){
        super(Jenis_Kendaraan.KAPAL);
        this.Lebar = Lebar;
        this.Panjang = Panjang;
        this.Kapasitas = Kapasitas;
        this.Jenis = Jenis;
    }

    public String Get_Lebar(){
        return Lebar;
    }

    public String Get_Panjang(){
        return Panjang;
    }
    public String Get_Kapasitas(){
        return Kapasitas;
    }
    public String Get_Jenis(){
        return Jenis;
    }
    @Override
    public String Get_Data_Kendaraan(){
        return Lebar + Panjang + Kapasitas + Jenis;
    }
}
