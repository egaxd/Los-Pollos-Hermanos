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

    public int readInt(boolean positivo){
        if(positivo){
            int num;
            boolean approved=false;
            do{
                num = readInt();
                approved=true;
                if(num<0){
                    System.out.print("\tPlease, introduce un número entero positivo: ");
                    approved= false;
                }
            }while(!approved);
            return num;
        }
        else return readInt();  
    }

    public int readInt(int lowLimitInclusive, int highLimitInclusive){
        int num;
        boolean approved=false;
        do{
            approved = true;
            num = readInt();
            if(num<lowLimitInclusive){
                System.out.println("\tPlease, introduce un número mayor o igual a: "+lowLimitInclusive);
                approved = false;
            }
            if(highLimitInclusive<num){
                System.out.println("\tPlease, introduce un número menor o igual a: "+highLimitInclusive);
                approved = false;
            }
        }while(!approved);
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

    public boolean confirmationReader() {
        boolean isValid = false;
        char c='.';
        do{
            String aux = scan.nextLine();
                if(!aux.isEmpty()){
                    c = aux.charAt(0);
                if(c == 'y' || c == 'Y' || c == 'n' || c == 'N') isValid = true;
                }
            if(!isValid)System.out.print("\tError: Ingrese un carácter valido: ");
        } while (!isValid);

        return c == 'Y' || c == 'y';
    }

    public double readDouble() {
        String aux;
        boolean notApproved = false;
        double num = 0;
        do {
            try {
                notApproved = false;
                aux = scan.nextLine();
                num = Double.parseDouble(aux);
            } catch (NumberFormatException e) {
                notApproved = true;
                System.out.print("\tPor favor, introduce solo números: ");
            }
        } while (notApproved);

        return num;
    }

    public double readDouble(boolean positivo) {
        if (positivo) {
            double num;
            boolean approved = false;
            do {
                num = readDouble();
                approved = true;
                if (num < 0) {
                    System.out.print("\tPor favor, introduce un número positivo: ");
                    approved = false;
                }
            } while (!approved);
            return num;
        } else {
            return readDouble();
        }
    }
}