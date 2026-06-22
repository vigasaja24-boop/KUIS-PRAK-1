package MAIN;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import FACTORY.*;
import MODEL.*;
import UTILITY.*;

public class Utama {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Daftar_Kendaraan> DK = new ArrayList<>();

        int menu;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Tambah Bentuk");
            System.out.println("2. Tampilkan Semua Bentuk");
            System.out.println("0. Keluar");

            System.out.print("Pilih : ");
            menu = sc.nextInt();

            switch (menu) {

                case 1:

                    System.out.println("\n1. Motor");
                    System.out.println("2. Mobil");
                    System.out.println("3. Helikopter");
                    System.out.println("4. Kapal");

                    System.out.print("Pilih Kendaraan : ");
                    int k = sc.nextInt();

                    switch (k) {

                        case 1:

                            System.out.print("Masukkan Nomor Polisi : ");
                            String Np = sc.nextLine();

                            System.out.print("Masukkan Model : ");
                            String Mod = sc.nextLine();

                            DK.add(
                                    Pabrik.Buat_Daftar_Kendaraan(Np, Mod));

                            break;
                        
                        case 2:

                            System.out.print("Masukkan Nomor Polisi : ");
                            String NpM = sc.nextLine();

                            System.out.print("Masukkan Model : ");
                            String ModM = sc.nextLine();

                            System.out.print("Masukkan Kapasitas : ");
                            String KapM = sc.nextLine();

                            System.out.print("Masukkan Jenis Bahan Bakar : ");
                            String JBBM = sc.nextLine();

                            DK.add(
                                    Pabrik.Buat_Daftar_Kendaraan(NpM, ModM, KapM,JBBM));

                            break;
                        
                        case 3:

                            System.out.print("Masukkan Kapasitas : ");
                            String KapK = sc.nextLine();

                            System.out.print("Masukkan Penggunaan : ");
                            String Peng = sc.nextLine();

                            DK.add(
                                    Pabrik.Buat_Daftar_Kendaraan(KapK, Peng));

                            break;
                        
                        case 4:

                            System.out.print("Masukkan Lebar : ");
                            String L = sc.nextLine();

                            System.out.print("Masukkan Panjang : ");
                            String P = sc.nextLine();

                            System.out.print("Masukkan Jenis : ");
                            String Jen = sc.nextLine();

                            System.out.print("Masukkan Kapasitas : ");
                            String KapKK = sc.nextLine();

                            DK.add(
                                    Pabrik.Buat_Daftar_Kendaraan(L, P, Jen,KapKK));

                            break;
                    }
                        break;
                        
                case 2:

                    System.out.println("\n===== DAFTAR KENDARAAN =====");

                    for (Daftar_Kendaraan Kendaraan : DK) {
                        util.tampilkanKendaraan(Kendaraan);
                    }

                    break;
            }

        } while (menu != 0);
    
        sc.close();
    }
}
