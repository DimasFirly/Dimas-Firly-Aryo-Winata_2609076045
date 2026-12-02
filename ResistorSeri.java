import java.util.Scanner;

public class ResistorSeri {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah resistor: ");
        int n = input.nextInt();

        double[] r = new double[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("R" + (i + 1) + " (ohm): ");
            r[i] = input.nextDouble();
            total = total + r[i];
        }

        System.out.print("Tegangan sumber (volt): ");
        double v = input.nextDouble();

        double arus = v / total;

        System.out.println("Resistansi total: " + total + " ohm");
        System.out.println("Arus rangkaian: " + arus + " A");

        for (int i = 0; i < n; i++) {
            System.out.println("Tegangan di R" + (i + 1) + ": " + (arus * r[i]) + " volt");
        }
    }
}