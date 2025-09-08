package com;
import com.clases.*;

public class Application {
	public static void main(String[] args) {
		
		TiendaElectronica tienda = new TiendaElectronica();
		
		Televisor televisor1 = new Televisor("Monitor Gigabyte", 60000.0, 3, 27, 1920.1080);
		Televisor televisor2 = new Televisor("Televisor LG", 150000.0, 1, 30, 1920.1080);
		
		ComputadoraPortatil compu1 = new ComputadoraPortatil("Lenovo IdeaPad", 1000000.0, 4, 20, 1920.1080, "Lenovo", 16, 9781234);
		ComputadoraPortatil compu2 = new ComputadoraPortatil("Acer Notebook", 400000.0, 0, 16, 1080.720, "Acer", 4, 8450292);
		
		tienda.añadirProducto(televisor1);
		tienda.añadirProducto(televisor2);
		tienda.añadirProducto(compu1);
		tienda.añadirProducto(compu2);
		
		tienda.verProductos();
		
		tienda.ventaProducto("Monitor Gigabyte", 2);
		tienda.ventaProducto("Televisor LG", 1);
		tienda.ventaProducto("Lenovo IdeaPad", 3);
		tienda.ventaProducto("Acer Notebook", 1);
		
		tienda.verProductos();
	}
}
