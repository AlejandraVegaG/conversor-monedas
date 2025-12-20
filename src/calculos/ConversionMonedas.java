package calculos;

import com.google.gson.Gson;
import modelos.Moneda;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

public class ConversionMonedas {
    private Moneda moneda;
    private Moneda otraMoneda;
    private int opConversion;
    private double valor;

    private String direccionAPI = "https://v6.exchangerate-api.com/v6/";

    public ConversionMonedas() {
    }

    // TODO: HACER MENU
    public String getMenu(){
        return "1) Euro a Pesos mexicanos \n"+
                "2) Pesos mexicanos a Euro \n"+
                "3) Dólar a Pesos mexicanos \n"+
                "4) Pesos mexicanos a Dólar \n"+
                "5) Yen a Pesos mexicanos \n"+
                "6) Pesos mexicanos a Yen \n"+
                "7) Salir"
                ;
    }

    // TODO: HACER VALORES EN BASE A MENU
    public void setConversión(int opConversion){
        switch (opConversion){
            case 1:
                this.moneda = new Moneda("EUR");
                this.otraMoneda = new Moneda("MXN");
                break;
            case 2:
                this.moneda = new Moneda("MXN");
                this.otraMoneda = new Moneda("EUR");
                break;
            case 3:
                this.moneda = new Moneda("USD");
                this.otraMoneda = new Moneda("MXN");
                break;
            case 4:
                this.moneda = new Moneda("MXN");
                this.otraMoneda = new Moneda("USD");
                break;
            case 5:
                this.moneda = new Moneda("JPY");
                this.otraMoneda = new Moneda("MXN");
                break;
            case 6:
                this.moneda = new Moneda("MXN");
                this.otraMoneda = new Moneda("JPY");
                break;
            default:
                break;
        }
    }

    public double convertir(double cantidad) throws IOException, InterruptedException {

        this.callApi();
        this.otraMoneda.setCantidad( this.otraMoneda.getCantidad() * cantidad) ;
        this.moneda.setCantidad(cantidad);

        return this.otraMoneda.getCantidad();
    }

    /* Call and get the conversion value
    * use for the API:
    * this.moneda.getCcodigoNombre
    * this.otraMoneda.getCcodigoNombre
    * saves on
    * this.otraMoneda (att: cantidad) <- method: getConversorMonedas(...)
    * */
    private void callApi() throws IOException, InterruptedException {
        Gson gson = new Gson();
        Properties props = new Properties();

        props.load(new FileInputStream("config.properties"));
        String API_KEY = props.getProperty("API_KEY");
        this.direccionAPI += API_KEY + "/pair/"
                + this.moneda.getCodigoNombre()
                + "/"
                + this.otraMoneda.getCodigoNombre();

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(this.direccionAPI))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());

        String responseJson = response.body();
        this.getConversorMonedas(
                gson.fromJson(responseJson, ConversionMonedasExAPI.class)
        );
    }

    private void getConversorMonedas(ConversionMonedasExAPI conversor) {
        this.otraMoneda.setCantidad(Double.parseDouble(conversor.conversion_rate()));
    }

    public String conversionTitle(){
        return "Conversión: " + moneda.getCodigoNombre() + " A " + otraMoneda.getCodigoNombre();
    }

    @Override
    public String toString() {
        return "El valor de "
                + this.moneda.toString()
                + " equivale a: "
                + this.otraMoneda.toString();
    }
}
