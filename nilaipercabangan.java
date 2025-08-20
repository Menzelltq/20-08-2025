package ifelse;
import java.util.Scanner;
public class nilaipercabangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai: ");
        int nilai = input.nextInt();

        if (nilai >= 80) {
            System.out.println("Nilai A");
        } else if (nilai >= 60) {
            System.out.println("Nilai B");
        } else if (nilai >= 40) {
            System.out.println("Nilai C");
        } else {
            System.out.println("Nilai D");
        }
        input.close();
    }
}