package MODEL;

import ENUM.Jenis_Kendaraan;

public abstract class Mobil extends Daftar_Kendaraan {

    private final String Nomor_Polisi;
    private final String Model;
    private final String Kapasitas;
    private final String Jenis_BB; //Bahan Bakar

    public Mobil (String Nomor_Polisi, String Model, String Kapasitas, String Jenis_BB){
        super(Jenis_Kendaraan.MOBIL);
        this.Nomor_Polisi = Nomor_Polisi;
        this.Model = Model;
        this.Kapasitas = Kapasitas;
        this.Jenis_BB = Jenis_BB;
    }

    public String Get_Nomor_Polisi(){
        return Nomor_Polisi;
    }

    public String Get_Model(){
        return Model;
    }
    public String Get_Kapasitas(){
        return Kapasitas;
    }
    public String Get_Jenis_BB(){
        return Jenis_BB;
    }
    @Override
    public String Get_Data_Kendaraan(){
        return Nomor_Polisi + Model + Kapasitas + Jenis_BB;
    }
}
