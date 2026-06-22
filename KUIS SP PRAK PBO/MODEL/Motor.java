package MODEL;

import ENUM.Jenis_Kendaraan;

public abstract class Motor extends Daftar_Kendaraan {

    private final String Nomor_Polisi;
    private final String Model;

    public Motor (String Nomor_Polisi, String Model){
        super(Jenis_Kendaraan.MOTOR);
        this.Nomor_Polisi = Nomor_Polisi;
        this.Model = Model;
    }

    public String Get_Nomor_Polisi(){
        return Nomor_Polisi;
    }

    public String Get_Model(){
        return Model;
    }
    @Override
    public String Get_Data_Kendaraan(){
        return Nomor_Polisi + Model;
    }
}
