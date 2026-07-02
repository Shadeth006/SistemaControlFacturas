package sistemacontrolfacturas;

import javax.swing.JOptionPane;

/**
 * clase principal que controla el flujo de la aplicacion.
 * @author jafeth
 */
public class SistemaControlFacturas {

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "--- Sistema de Control de Facturas ---", "Bienvenido", JOptionPane.INFORMATION_MESSAGE);
        
        // 1. lectura de datos del vendedor
        String nombreEmpresa = JOptionPane.showInputDialog("Nombre de la Empresa:");
        String nombreV = JOptionPane.showInputDialog("Nombre del Agente:");
        String apellidosV = JOptionPane.showInputDialog("Apellidos del Agente:");
        String cedulaV = JOptionPane.showInputDialog("Cédula del Agente:");
        String codigoV = JOptionPane.showInputDialog("Código del Agente:");
        String sucursalV = JOptionPane.showInputDialog("Sucursal:");
        
        int vehiculoOpt = JOptionPane.showConfirmDialog(null, "¿Tiene vehículo propio?", "Vehículo", JOptionPane.YES_NO_OPTION);
        boolean tieneVehiculo = (vehiculoOpt == JOptionPane.YES_OPTION);

        // instancia unica del vendedor
        Vendedor vendedor = new Vendedor(nombreV, apellidosV, cedulaV, codigoV, sucursalV, tieneVehiculo, nombreEmpresa);

        char continuar = 'S';
        String nombreMesReporte = "";

        // 2. ciclo de control dinamico de facturas
        while (continuar == 'S' || continuar == 's') {
            
            // datos del cliente de esta factura
            String nomCliente = JOptionPane.showInputDialog("Nombre del Cliente:");
            String cedCliente = JOptionPane.showInputDialog("Cédula del Cliente:");
            Cliente cliente = new Cliente(nomCliente, cedCliente);

            // datos de la factura
            String codFactura = JOptionPane.showInputDialog("Código de Factura:");
            double montoFactura = Double.parseDouble(JOptionPane.showInputDialog("Monto de la Factura:"));
            
            // validacion obligatoria del mes (1 al 12)
            int mesNum = 0;
            do {
                mesNum = Integer.parseInt(JOptionPane.showInputDialog("Número de Mes (1-12):"));
                if (mesNum < 1 || mesNum > 12) {
                    JOptionPane.showMessageDialog(null, "Mes inválido. Ingrese un valor de 1 a 12.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } while (mesNum < 1 || mesNum > 12);
            
            nombreMesReporte = transformarMes(mesNum); // conversion y almacenamiento

            int cantElectricos = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos Eléctricos:"));
            int cantAutomotrices = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos Automotrices:"));
            int cantConstruccion = Integer.parseInt(JOptionPane.showInputDialog("Cantidad de productos de Construcción:"));
            String estadoFactura = JOptionPane.showInputDialog("Estado de la Factura:");

            // crear el objeto factura individual
            Factura factura = new Factura(codFactura, montoFactura, mesNum, cantElectricos, cantAutomotrices, cantConstruccion, estadoFactura, cliente);

            // 3. procesamiento de reglas de negocio
            double comisionFactura = 0;
            int puntosFactura = 0;

            // regla especial: contiene los 3 tipos de productos simultaneamente
            if (factura.getCantElectricos() > 0 && factura.getCantAutomotrices() > 0 && factura.getCantConstruccion() > 0) {
                comisionFactura += factura.getMontoFactura() * 0.10;
                puntosFactura += 3;
                
                // exclusion: solo se le puede agregar el bono por monto > 50,000
                if (factura.getMontoFactura() > 50000) {
                    comisionFactura += factura.getMontoFactura() * 0.05;
                    puntosFactura += 1;
                }
            } else {
                // evaluacion individual por categorias si no cumple la regla especial
                
                // productos electricos
                if (factura.getCantElectricos() >= 3) {
                    comisionFactura += factura.getMontoFactura() * 0.04;
                } else if (factura.getCantElectricos() > 0) {
                    comisionFactura += factura.getMontoFactura() * 0.02;
                }
                if (factura.getCantElectricos() > 0) {
                    puntosFactura += 1;
                    comisionFactura += calculaErroneo(factura.getMontoFactura()); // requisito del metodo calculaerroneo
                }

                // productos automotrices
                if (factura.getCantAutomotrices() > 4) {
                    comisionFactura += factura.getMontoFactura() * 0.04;
                } else if (factura.getCantAutomotrices() > 0) {
                    comisionFactura += factura.getMontoFactura() * 0.02;
                }
                if (factura.getCantAutomotrices() > 0) {
                    puntosFactura += 1;
                }

                // productos de construccion
                if (factura.getCantConstruccion() > 0) {
                    comisionFactura += factura.getMontoFactura() * 0.08;
                    puntosFactura += 2;
                }

                // condicion por monto superior a 50,000
                if (factura.getMontoFactura() > 50000) {
                    comisionFactura += factura.getMontoFactura() * 0.05;
                    puntosFactura += 1;
                }
            }

            // acumular los resultados calculados directamente en el vendedor
            vendedor.agregarVenta(factura.getMontoFactura());
            vendedor.agregarComision(comisionFactura);
            vendedor.agregarPuntos(puntosFactura);
            vendedor.incrementarFacturas();

            // preguntar condicion de salida del ciclo
            String resp = JOptionPane.showInputDialog("¿Desea ingresar otra factura? (S/N):");
            if (resp != null && !resp.isEmpty()) {
                continuar = resp.charAt(0);
            } else {
                continuar = 'N';
            }
        }

        // 4. finalizacion del proceso y calculo del bono extra
        vendedor.calcularBonoExtra();
        
        // mostrar el reporte final estructurado
        imprimirReporteFinal(vendedor, nombreMesReporte);
    }

    /**
     * metodo requerido: calcula el 1% de error sobre el monto de la factura.
     */
    public static double calculaErroneo(double monto) {
        return monto * 0.01;
    }

    /**
     * metodo requerido: retorna el 20% del total de las facturas.
     */
    public static double CalculoPuntosExtra(double totalFacturas) {
        return totalFacturas * 0.20;
    }

    /**
     * transforma el numero de mes en su equivalente en formato texto.
     */
    public static String transformarMes(int numeroMes) {
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", 
                          "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        return meses[numeroMes - 1];
    }

    /**
     * despliega la informacion final en una ventana limpia.
     */
    public static void imprimirReporteFinal(Vendedor v, String mes) {
        String vehiculoTexto = v.isTieneVehiculo() ? "si cuenta con vehículo propio" : "no cuenta con vehículo propio";
        String bonoTexto = (v.getCantidadFacturas() > 3 || v.getTotalVentas() > 300000)
                ? "El agente vendedor LOGRÓ el objetivo del BONO EXTRA."
                : "El agente vendedor no logro el objetivo de llegar al BONO EXTRA.";

        String reporte = "Empresa: " + v.getNombreEmpresa() + "\n"
                + "El Agente Vendedor “" + v.getNombre() + " " + v.getApellidos() + "” código: " + v.getCodigo() + " en el mes de " + mes + ".\n"
                + "Vendió un total de " + v.getTotalVentas() + " en facturas\n"
                + "Obtuvo un total en comisiones de " + v.getTotalComisiones() + "\n"
                + bonoTexto + "\n"
                + "Puntos obtenidos por el vendedor: " + v.getTotalPuntos() + "\n"
                + "El Agente Vendedor " + vehiculoTexto + "\n"
                + "Sucursal: " + v.getSucursal();

        JOptionPane.showMessageDialog(null, reporte, "Reporte de Comisiones - " + v.getNombreEmpresa(), JOptionPane.INFORMATION_MESSAGE);
    }
}