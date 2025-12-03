import com.google.gson.Gson;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Properties;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args){

        Gson gson = new Gson();
        Properties props = new Properties();
        try {
            props.load(new FileInputStream("config.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String apiKey = props.getProperty("API_KEY");
        Scanner scanner = new Scanner(System.in);

        int menu_op = 0;
        do{
            try {
                System.out.println("Escribe: ");
                menu_op = scanner.nextInt();
            }catch (InputMismatchException nfe){//InputMismatchException
                System.out.println("Uys! Solo tenemos las siguientes opciones");
                scanner.nextLine(); // Limpia la entrada basura
                continue; //  pasa a la siguiente iteración
            }
        }while (menu_op != 7);

        System.out.println(apiKey);
        System.out.println("Muchas gracias por usar el conversor.\n¡Excelente día!");

    }
}
