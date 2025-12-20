import calculos.ConversionMonedas;
import com.google.gson.Gson;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.net.URLEncoder;
import java.util.InputMismatchException;
import java.util.Properties;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args){
        int menu_op = 0;
        Scanner scanner = new Scanner(System.in);

        //EUR TO MXN 1euro = 21.1853
        //base_code:"EUR"
        //"target_code":"MXN",
        // "conversion_rate":21.1853
        double cantidad = 0.0;

        while(menu_op != 7){
            try {
                ConversionMonedas conversion = new ConversionMonedas();
                System.out.println("-----------------------------------------");
                System.out.println("¡Bienvenido al conversor!");
                System.out.println(conversion.getMenu());
                System.out.println("Escriba su elección: ");
                menu_op = scanner.nextInt();
                if(menu_op<7) {
                    conversion.setConversión(menu_op);

                    System.out.println(conversion.conversionTitle());
                    System.out.println("-----------------------------------------");
                    System.out.println("Escriba la cantidad: ");
                    cantidad = scanner.nextDouble();
                    conversion.convertir(cantidad);
                    System.out.println(conversion);

                }

            }
            catch (InputMismatchException nfe){//InputMismatchException
                System.out.println("Uys! Solo tenemos las siguientes opciones");
                scanner.nextLine(); // Limpia la entrada basura
                continue; //  pasa a la siguiente iteración
            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }
            catch (InterruptedException e) {
                System.out.println("Ha ocurrido un error inesperado: Se interrumpió el proceso.");
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Muchas gracias por usar el conversor.\n¡Excelente día!");

    }
}
