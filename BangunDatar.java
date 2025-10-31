
package pertemuan4;

import java.util.Scanner;

public class BangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double hasil;
        
        System.out.println("Pilihan menu bangun datar");
        System.out.println("1.luas persegi");
        System.out.println("2.luas segitiga");
        System.out.println("3.luas lingkaran");
        System.out.println("4.luas trapesium");
        System.out.println("5.luas layang-layang");
        System.out.print("pilih apa yang ingin di cari luas nya : (1-5) : ");
        int pilihan  = input.nextInt();
        
        switch (pilihan){
            case 1 : {
                System.out.print("masukan sisi persegi : ");
                double sisi = input.nextDouble();
                hasil  = sisi * sisi;
                System.out.println("luas persegi adalah : " + hasil);
                break;
            }
            case 2: {
                System.out.print("masukan alas : ");
                double alas = input.nextDouble();
                System.out.print("masukan tinggi : ");
                double tinggi = input.nextDouble();
                hasil = 0.5 * alas * tinggi;
                System.out.println("luas segitiga adalah : " + hasil);
                break;
            }
            case 3 : {
                System.out.print("masukan jari : ");
                double jari = input.nextDouble();
                hasil = 3.14 * (jari * jari);
                System.out.println("luas lingkaran adalah : " + hasil);
                break;
            }
            case 4 : {
                System.out.print("masukan sisi atas : ");
                double sisiatas = input.nextDouble();
                System.out.print("masukan sisi bawah : ");
                double sisibawah = input.nextDouble();
                System.out.print("masukan tinggi : ");
                double tinggi = input.nextDouble();
                
                hasil = (sisiatas + sisibawah) * tinggi/2;
                System.out.println("luas trapesium adalah : " + hasil);
                break;
            }
            case 5 : {
                System.out.print("masukan diagonal 1 : ");
                double diagonal1 = input.nextDouble();
                System.out.print("masukan diagonal 2 : ");
                double diagonal2 = input.nextDouble();
                
                hasil = diagonal1 * diagonal2/2;
                System.out.println("luas layang layang adalah : " + hasil);
                break;
            }
            default : {
                System.out.println("input tidak valid!!!");
            }
        }
            
            
            
    }
}
