package sistemacontrolfacturas;

/**
 * clase que encapsula los datos individuales de una factura.
 * @author jafeth
 */
public class Factura {
    private String codigoFactura;
    private double montoFactura;
    private int numMes;
    private int cantElectricos;
    private int cantAutomotrices;
    private int cantConstruccion;
    private String estadoFactura;
    private Cliente cliente;

    // constructor completo
    public Factura(String codigoFactura, double montoFactura, int numMes, int cantElectricos, int cantAutomotrices, int cantConstruccion, String estadoFactura, Cliente cliente) {
        this.codigoFactura = codigoFactura;
        this.montoFactura = montoFactura;
        this.numMes = numMes;
        this.cantElectricos = cantElectricos;
        this.cantAutomotrices = cantAutomotrices;
        this.cantConstruccion = cantConstruccion;
        this.estadoFactura = estadoFactura;
        this.cliente = cliente;
    }

    // getters y setters
    public String getCodigoFactura() { return codigoFactura; }
    public double getMontoFactura() { return montoFactura; }
    public int getNumMes() { return numMes; }
    public int getCantElectricos() { return cantElectricos; }
    public int getCantAutomotrices() { return cantAutomotrices; }
    public int getCantConstruccion() { return cantConstruccion; }
    public String getEstadoFactura() { return estadoFactura; }
    public Cliente getCliente() { return cliente; }
}