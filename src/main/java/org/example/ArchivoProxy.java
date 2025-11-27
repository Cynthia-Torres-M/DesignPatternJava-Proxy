package org.example;

public class ArchivoProxy implements Archivo {

    private String nombre;
    private ArchivoReal archivoReal;
    private boolean tienePermiso;

    public ArchivoProxy(String nombre, boolean tienePermiso) {
        this.nombre = nombre;
        this.tienePermiso = tienePermiso;
    }

    @Override
    public void abrir() {
        if (!tienePermiso) {
            System.out.println("Acceso denegado al archivo: " + nombre);
            return;
        }

        // Crea el objeto real solo si se necesita (lazy loading)
        if (archivoReal == null) {
            archivoReal = new ArchivoReal(nombre);
        }

        archivoReal.abrir();
    }
}
