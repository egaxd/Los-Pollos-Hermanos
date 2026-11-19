package util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Reader {
    public static final Scanner scan = new Scanner(System.in);

    public int readInt(){
        String aux ;
        boolean notApproved=false;
        int num=0;
        do {
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Integer.parseInt(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.print("\tPlease, introduce solo números y sin decimales: ");
            }
        } while (notApproved);

        return num;
    }

    public float readFloat(){
        String aux ;
        boolean notApproved=false;
        float num=0;
        do {
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Float.parseFloat(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.print("\tPor favor, introduce solo números: ");
            }
        } while (notApproved);

        return num;
    }

    public String readString() {
        return scan.nextLine();
    }

    public String readDate() {
        boolean fechaV = false;
        String fecha = "date";
        do {
            try {
                fecha = scan.nextLine();
                LocalDate.parse(fecha);
                fechaV = true;
            } catch(DateTimeParseException e) {
                System.out.print("\tError: Ingrese una fecha en el formato indicado: ");
            }
        } while (!fechaV);

        return fecha;
    }

    public static boolean confirmationReader() {
        boolean isValid = false;
        char c;
        do{
            c = scan.nextLine().charAt(0);
            if(c == 'y' || c == 'Y' || c == 'n' || c == 'N')
                isValid = true;
            else
                System.out.print("\tError: Ingrese un carácter valido");
        } while (!isValid);

        return c == 'Y' || c == 'y';
    }
}