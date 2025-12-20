package modelos;

public class Moneda {
    //EUR TO MXN 1euro = 21.1853
    //base_code:"EUR"
    //"target_code":"MXN",
    // "conversion_rate":21.1853
    private String codigoNombre;
    private double cantidad;

    public Moneda(String codigoNombre) {
        this.codigoNombre = codigoNombre;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public double getCantidad() {
        return this.cantidad;
    }

    public String getCodigoNombre() {
        return this.codigoNombre;
    }

    @Override
    public String toString() {
        return this.getCantidad() + this.getCodigoNombre();
    }
}
