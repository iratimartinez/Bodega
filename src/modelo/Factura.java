package modelo;

import java.util.ArrayList;

public class Factura {

    private String nombre;
    private String apellido;

    private ArrayList<LineaFactura> lineas = new ArrayList<>();

   
    public Factura(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }

    
    public void añadirLinea(String codigo, int cantidad, double totalLinea) {
        lineas.add(new LineaFactura(codigo, cantidad, totalLinea));
    }

    public void print() {
        System.out.println("Cliente: " + nombre + " " + apellido);

        for (LineaFactura l : lineas) {
            System.out.println(
                l.getCodigo() + " | " +
                l.getCantidad() + " | " +
                l.getTotalLinea()
            );
        }
    }
}
