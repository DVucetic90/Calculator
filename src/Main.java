import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Unesite prvi operand: ");
        double a = Double.parseDouble(scanner.nextLine());

        System.out.println("Unesite operaciju: ");
        String operacija = scanner.nextLine();

        System.out.println("Unesite drugi operand: ");
        double b = Double.parseDouble(scanner.nextLine());

        Kalkulator kalkulator = new Kalkulator(a,b);


        if (operacija.contains("+")) {
            System.out.println("Rezultat sabiranja ova dva operanda je: " + kalkulator.add());
        }
        else if (operacija.contains("-")) {
            System.out.println("Rezultat oduzimanja ova dva operanda je: " + kalkulator.sub());
        }
        else if (operacija.contains("*")) {
            System.out.println("Rezultat mnozenja ova dva operanda je: " + kalkulator.mul());
        }
        else if (operacija.contains("/") && b == 0) {
            System.out.println("Ne mozes da delis na nulom MAJMUNE!!!");
        }
        else if (operacija.contains("/")) {
            System.out.println("Rezultat deljenja ova dva operanda je: " + kalkulator.div());
        }

        }
    }

