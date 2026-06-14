package com.ucenm.ucenmapp.models;

public class Clientes
{
    private int id;
    private String nombre;
    private String apellido;
    private int edad;

    private String correo;

    public Clientes() {
    }


    public Clientes(int id, String nombre, String apellido, int edad, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public  String toString()
    {
        return nombre + " " + apellido + "\nEdad : " + edad + "\nCorreo : " + correo;
    }
}
