package modelo;

public interface IFacturacion {
	// Constante IVA (por defecto public static final)
	double IVA = 0.21;

	// Método obligatorio para las facturas
	public double calcularTotal();

}
