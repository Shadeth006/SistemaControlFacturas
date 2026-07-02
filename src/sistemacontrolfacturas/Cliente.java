package sistemacontrolfacturas;

/**
 * clase que encapsula la informacion del cliente.
 * @author jafeth
 */
public class Cliente {
    private String nombre;
    private String cedula;

    // constructor completo
    public Cliente(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    // metodos getters y setters (encapsulamiento)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
}