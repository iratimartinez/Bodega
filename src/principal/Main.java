package principal;

import modelo.Factura;

public class Main {

    public static void main(String[] args) {

        Factura factura = new Factura("Juan", "Pérez");

        factura.añadirLinea("A001", 2, 20);
        factura.añadirLinea("B002", 1, 15);

        factura.print();
    }
}