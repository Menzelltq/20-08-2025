package ifelse;
import java.util.Scanner;

public class brow {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int usia;

        System.out.println("Berapa usiamu? ");
        usia = input.nextInt();

        if (usia >= 5 && usia <= 9) {
            System.out.println("kamu masih anak anak");
        } else if (usia >= 10 && usia <= 18) {
            System.out.println("kamu masih remaja");
        } else {
            System.out.println("kamu dewasa");
        
        input.close();
        }
    }
}
