
package pertemuan4;

import java.util.Scanner;

public class kodehari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukan kode hari : (1-7) : ");
        int pilihan = input.nextInt();
        
        switch(pilihan){
            case 1 : {
                System.out.println("kode " + pilihan + " adalah hari senin");
                break;
            }
            case 2 : {
                System.out.println("kode " + pilihan + " adalah hari selasa");
                break;
            }
            case 3 : {
                System.out.println("kode " + pilihan + " adalah hari rabu");
                break;
            }
            case 4 : {
                System.out.println("kode " + pilihan + " adalah hari rabu");
                break;
            }
            case 5 : {
                System.out.println("kode " + pilihan + " adalah hari rabu");
                break;
            }
            case 6 : {
                System.out.println("kode " + pilihan + " adalah hari rabu");
                break;
            }
            case 7 : {
                System.out.println("kode " + pilihan + " adalah hari rabu");
                break;
            }
            default : {
                System.out.println("input tidak valid");
                break;
            }
        }
    }
}
