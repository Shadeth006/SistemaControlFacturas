package sistemacontrolfacturas;

/**
 * clase que almacena los datos del agente y acumula sus metricas mensuales.
 * @author jafeth
 */
public class Vendedor {
    private String nombre;
    private String apellidos;
    private String cedula;
    private String codigo;
    private String sucursal;
    private boolean tieneVehiculo;
    private String nombreEmpresa;
    
    // acumuladores globales requeridos para el reporte mensual
    private double totalVentas;
    private double totalComisiones;
    private int totalPuntos;
    private int cantidadFacturas;

    // constructor completo
    public Vendedor(String nombre, String apellidos, String cedula, String codigo, String sucursal, boolean tieneVehiculo, String nombreEmpresa) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.codigo = codigo;
        this.sucursal = sucursal;
        this.tieneVehiculo = tieneVehiculo;
        this.nombreEmpresa = nombreEmpresa;
        this.totalVentas = 0.0;
        this.totalComisiones = 0.0;
        this.totalPuntos = 0;
        this.cantidadFacturas = 0;
    }

    // metodos para acumular datos progresivamente
    public void agregarVenta(double monto) { this.totalVentas += monto; }
    public void agregarComision(double comision) { this.totalComisiones += comision; }
    public void agregarPuntos(int puntos) { this.totalPuntos += puntos; }
    public void incrementarFacturas() { this.cantidadFacturas++; }

    // evaluacion del bono extra al finalizar el ciclo
    public void calcularBonoExtra() {
        if (this.cantidadFacturas > 3 || this.totalVentas > 300000) {
            this.totalComisiones += 20000;
        }
    }

    // getters y setters
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getCedula() { return cedula; }
    public String getCodigo() { return codigo; }
    public String getSucursal() { return sucursal; }
    public boolean isTieneVehiculo() { return tieneVehiculo; }
    public String getNombreEmpresa() { return nombreEmpresa; }
    public double getTotalVentas() { return totalVentas; }
    public double getTotalComisiones() { return totalComisiones; }
    public int getTotalPuntos() { return totalPuntos; }
    public int getCantidadFacturas() { return cantidadFacturas; }
}