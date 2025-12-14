package smellyproject;

import java.util.Scanner;

public class InputReader {

    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public double readDouble() {
        while (true) {
            try {
                String line = scanner.nextLine();
                if (line == null || line.trim().isEmpty()) {
                    System.out.print("Input kosong, masukkan angka: ");
                    continue;
                }
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.print("Bukan angka, coba lagi: ");
            }
        }
    }

    public int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine();
                if (line == null || line.trim().isEmpty()) {
                    System.out.print("Input kosong, masukkan angka integer: ");
                    continue;
                }
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Bukan integer, coba lagi: ");
            }
        }
    }
}