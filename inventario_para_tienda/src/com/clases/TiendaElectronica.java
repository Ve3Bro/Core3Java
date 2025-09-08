package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
	ArrayList<ProductoElectrodomestico> listaDeProductos;
	
	public TiendaElectronica(){
		this.listaDeProductos = new ArrayList<>();
	}
	
	
	public ArrayList<ProductoElectrodomestico> getListaDeProductos() {
		return listaDeProductos;
	}


	public void setListaDeProductos(ArrayList<ProductoElectrodomestico> listaDeProductos) {
		this.listaDeProductos = listaDeProductos;
	}


	public void añadirProducto(ProductoElectrodomestico producto){
		this.listaDeProductos.add(producto);
		System.out.println("Producto añadido correctamente");
	}
	
	public void verProductos(){
		for(ProductoElectrodomestico producto : listaDeProductos) {
			producto.mostrarInformacion();
		}
	}
	
	public ProductoElectrodomestico buscarProducto(String nombre){
		for (ProductoElectrodomestico producto : listaDeProductos) {
			if(producto.getNombre().equalsIgnoreCase(nombre)) {
				return producto;
			};
		}
		System.out.print("Producto no valido");
		return null;
	}
	public void ventaProducto(String nombre, int cantidad) {
		ProductoElectrodomestico producto = buscarProducto(nombre);
		if(producto != null) {
			if(producto.getCantInventario() >= cantidad){
				producto.setCantInventario(producto.getCantInventario() - cantidad);
				System.out.println("Venta realizada correctamente: " + nombre + ", Cantidad: " + cantidad);
				}
			else if(producto.getCantInventario() > 0) {
				System.out.println("Venta fallida, solo hay " + producto.getCantInventario() + "unidades de " + nombre + "disponibles.");
			}
			else {
				System.out.println("Lo lamentamos mucho, este producto se encuentra agotado.");
			}
		}
		else {
			System.out.println("No se encuentran productos con el nombre " + nombre + ".");
		}
	}
}
