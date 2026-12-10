package lt.vcd.Task1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner in = new Scanner(System.in);

        int kiek = 0;
        Scanner fileIn = null;
        do {
            try {
                System.out.print("Iveskite failo pavadinima: ");
                String file = in.next();
                fileIn = new Scanner(new File(file));
            } catch (FileNotFoundException e) {
                kiek++;
                System.out.println("Nepavyko surasti failo iveskite kita pavadinima");
                if (kiek == 3) {
                    System.exit(1);
                }
            }
        } while (fileIn == null);
        double perimetras = skaiciuotiPerimtra(fileIn);
        System.out.println("Trikampio perimetras: " + perimetras);
        System.out.print("Failas nuskaitytas");

        fileIn.close();


    }
    static double skaiciuotiPerimtra(Scanner failas) {
        double perimetras = 0;
        try {
            for (int i = 0; i < 3; i++) {
                double file = failas.nextDouble();
                if (file <= 0.0) {
                    throw new IllegalArgumentException();
                }
                perimetras += file;
                System.out.print(file + " ");
            }
        } catch (InputMismatchException e) {
            System.out.println("Ne visos kraštinės skaičiai");
            System.exit(1);
        } catch (NoSuchElementException e) {
            System.out.println("Nepakanka kraštinių");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.out.println("Netinkamas kraštinės ilgis");
            System.exit(1);
        }
        return perimetras;
    }
}
