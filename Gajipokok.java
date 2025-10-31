
package pertemuan4;

import java.util.Scanner;

public class Gajipokok {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double totalgaji;
        double tunjangan;
        
        System.out.println("GAJI POKOK KARYAWAN");
        System.out.print("masukan NIK : ");
        int nik = input.nextInt();
        input.nextLine();
        System.out.print("Masukan nama : ");
        String nama = input.nextLine();
        System.out.print("masukan golongan : ");
        int golongan = input.nextInt();
        
        if(golongan == 1){
            System.out.println("Status = menikah");
            double gaji = 1200000;
            System.out.println("gaji = " + gaji);
            tunjangan = 0.10 * gaji;
            totalgaji = gaji + tunjangan;
            System.out.println("total gaji : " + totalgaji);
        }else if(golongan == 2){
            System.out.println("Status = Belum menikah");
            double gaji = 1500000;
            System.out.println("total gaji : " + gaji);
        }else if(golongan == 3){
            System.out.println("Status =  Cerai");
            double gaji = 1750000;
            System.out.println("total gaji : " + gaji);
        }else if(golongan == 4){
            System.out.println("Status = Menikah dan Punya anak");
            double gaji = 2000000;
            tunjangan = 0.10 * gaji;
            System.out.print("Jumlah anak : ");
            int anak = input.nextInt();
            if(anak != 0){
                double tunjangananak = 0.05 * gaji * anak;
                totalgaji = tunjangan + tunjangananak;
                System.out.println("total gaji : " + totalgaji);
            }
            else{
                System.out.println("total gaji : " + gaji);
            }
        }else{
            System.out.println("input tidak valid");
        }
        
        
    }
}
