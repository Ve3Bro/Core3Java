package com.clases;

public class ComputadoraPortatil extends Televisor{
	private String marca;
	private int memoriaRam;
	private int numeroSerie;
	
	public ComputadoraPortatil(String nombre, double precio, int cantInventario, int tamañoPantalla, double resolucion, String marca, int memoriaRam, int numeroSerie){
		super(nombre, precio, cantInventario, tamañoPantalla, resolucion);
		this.marca = marca;
		this.memoriaRam = memoriaRam;
		this.numeroSerie = numeroSerie;
	}
	@Override
	public void mostrarInformacion(){
		System.out.println("");
		System.out.println("______________________________________________________________");
		System.out.println("|___________Informacion Tecnica Computadora Portatil_________|");
		System.out.println("|Nombre del Producto: " + nombre);
		System.out.println("|Marca del Producto: " + marca);
		System.out.println("|Numero de serie del Producto: " + numeroSerie);
		System.out.println("|Tamaño de Pantalla: " + tamañoPantalla);
		System.out.println("|Resolucion de Pantalla: " + resolucion);
		System.out.println("|Memoria RAM: " + memoriaRam);
		System.out.println("|Precio del Producto: $" + precio);
		System.out.println("|Cantidad de Inventario: " + cantInventario);
		System.out.println("|_____________________________________________________________|");
	}
}
