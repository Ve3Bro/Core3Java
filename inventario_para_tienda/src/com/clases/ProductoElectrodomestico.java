package com.clases;

public class ProductoElectrodomestico {
	protected String nombre;
	protected double precio;
	protected int cantInventario;
	
	public ProductoElectrodomestico() {
		nombre = "";
		precio = 0;
		cantInventario = 0;
	}
	public ProductoElectrodomestico(String nombre, double precio, int cantInventario) {
		this.nombre = nombre;
		this.precio = precio;
		this.cantInventario = cantInventario;
	}
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public int getCantInventario() {
		return cantInventario;
	}
	public void setCantInventario(int cantInventario) {
		this.cantInventario = cantInventario;
	}
	
	public void mostrarInformacion() {
		System.out.println("");
		System.out.println("______________________________________________________________");
		System.out.println("___________Informacion Tecnica Producto____________");
		System.out.println("|Nombre del Produto: " + nombre);
		System.out.println("|Precio del Producto: $" + precio);
		System.out.println("|Cantidad de Inventario: " + cantInventario);
		System.out.println("|_________________________________________________|");
	}
}
