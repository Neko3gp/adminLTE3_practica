package com.example.plantilla2; 

public class Orden {
    private String producto;

    public Orden(String producto) {
        this.producto = producto;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }
}