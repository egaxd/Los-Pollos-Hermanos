package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Reader {
    public static final Scanner scan = new Scanner(System.in);

    public int readInt(){
        String value;
        boolean notApproved;
        int num = 0;

        do {
            try {
                notApproved = false;
                value = scan.nextLine();
                num = Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                notApproved = true;
                System.out.print("\tError: ingrese solo un número entero sin decimales: ");
            }
        } while (notApproved);

        return num;
    }

    public int readInt(boolean positivo) {
        if (!positivo) return readInt();

        int num;

        do {
            num = readInt();
            if (num < 0) System.out.print("\tError: ingrese un número entero positivo: ");
        } while (num < 0);

        return num;
    }

    public int readInt(int lowLimitInclusive, int highLimitInclusive) {
        int num;
        boolean approved;

        do {
            approved = true;
            num = readInt();
            if (num < lowLimitInclusive) {
                System.out.print("\tError: ingrese un número mayor o igual a: " + lowLimitInclusive + ": ");
                approved = false;
            }
            if (highLimitInclusive < num) {
                System.out.print("\tError: ingrese un número menor o igual a: " + highLimitInclusive + ": ");
                approved = false;
            }
        } while (!approved);

        return num;
    }





    public String readString() {
        String value;

        do {
            value = scan.nextLine();
            if (value.trim().isEmpty()) {
                System.out.print("\tError: ingrese una cadena no vacía: ");
            }
        } while (value.trim().isEmpty());

        return value;
    }





    public float readFloat() {
        String value;
        boolean notApproved;
        float num = 0.0f;

        do {
            try {
                notApproved = false;
                value = scan.nextLine();
                num = Float.parseFloat(value.trim());
            } catch (NumberFormatException e) {
                notApproved = true;
                System.out.print("\tError: ingrese solo un número con parte decimal: ");
            }
        } while (notApproved);

        return num;
    }





    public double readDouble() {
        String value;
        boolean notApproved;
        double num = 0.0;

        do {
            try {
                notApproved = false;
                value = scan.nextLine();
                num = Double.parseDouble(value.trim());
            } catch (NumberFormatException e) {
                notApproved = true;
                System.out.print("\tError: ingrese solo un número con parte decimal: ");
            }
        } while (notApproved);

        return num;
    }

    public double readDouble(boolean positivo) {
        if (!positivo) return readDouble();

        double num;

        do {
            num = readDouble();
            if (num < 0) System.out.print("\tError: ingrese un número decimal positivo: ");
        } while (num < 0);

        return num;
    }





    public String readDate() {
        boolean fechaV = false;
        String fecha = "date";

        do {
            try {
                fecha = scan.nextLine().strip();
                LocalDate.parse(fecha);
                fechaV = true;
            } catch(DateTimeParseException e) {
                System.out.print("\tError: Ingrese una fecha en el formato indicado: ");
            }
        } while (!fechaV);

        return fecha;
    }

    public boolean confirmationReader() {
        boolean isValid = false;
        char c = '.';

        do{
            String aux = scan.nextLine();
                if (!aux.isEmpty()) {
                    c = aux.charAt(0);

                    if (c == 'y' || c == 'Y' || c == 'n' || c == 'N')
                        isValid = true;
                }
            if (!isValid)
                System.out.print("\tError: Ingrese un carácter valido: ");
        } while (!isValid);

        return c == 'Y' || c == 'y';
    }
}
