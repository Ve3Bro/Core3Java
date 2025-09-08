package com.clases;

public class Televisor extends ProductoElectrodomestico{
	protected int tamañoPantalla;
	protected double resolucion;
	
	public Televisor(String nombre, double precio, int cantInventario, int tamañoPantalla, double resolucion){
		super(nombre, precio, cantInventario);
		tamañoPantalla = 0;
		resolucion = 0;
	}

	@Override
	public void mostrarInformacion(){
		System.out.println("");
		System.out.println("______________________________________________________________");
		System.out.println("__________Informacion Tecnica Televisor____________");
		System.out.println("|Nombre del Producto: " + nombre);
		System.out.println("|Tamaño de Pantalla: " + tamañoPantalla);
		System.out.println("|Resolucion de Pantalla: " + resolucion);
		System.out.println("|Precio del Producto: $" + precio);
		System.out.println("|Cantidad de Inventario: " + cantInventario);
		System.out.println("|_________________________________________________|");
	}
}
