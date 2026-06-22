package MODEL;

import ENUM.Jenis_Kendaraan;

public abstract class Daftar_Kendaraan {

    private Jenis_Kendaraan IK; //Identitas Kendaraan

    public Daftar_Kendaraan (Jenis_Kendaraan IK){
        this.IK = IK;
    }

    public Jenis_Kendaraan Get_Nama_Kendaraan(){
        return IK;
    }
    public abstract String Get_Data_Kendaraan();
}
