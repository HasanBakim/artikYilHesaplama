import java.util.Scanner;
public class ArtikYilHesaplama {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int year,sonuc;
        System.out.print("Yıl Giriniz:");
        year = input.nextInt();
        sonuc = year % 4;

        switch(sonuc){
            case 0:
                System.out.print(year + " " + "bir artık Yıldır!");
                break;
            default:
                System.out.print(year + " " + "bir artık yıl değildir!");
        }

    }
    
}
