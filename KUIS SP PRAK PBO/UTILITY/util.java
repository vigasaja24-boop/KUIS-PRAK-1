package UTILITY;

import MODEL.Daftar_Kendaraan;

public class util {

        private util() {

    }
    public static void tampilkanKendaraan(Daftar_Kendaraan IK) {

        System.out.print(IK.Get_Nama_Kendaraan() + IK.Get_Data_Kendaraan());
    }
}