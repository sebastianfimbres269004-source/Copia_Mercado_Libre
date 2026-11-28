package com.mycompany.portafolio.entidades;

public class Usuario {
    private int id;
    private String nombre;
    private String usuario;
    private String perfil;
    
    // Nota: Por rúbrica, no se incluye la contraseña en el modelo.

    public Usuario() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}