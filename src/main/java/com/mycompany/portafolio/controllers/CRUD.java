package com.mycompany.portafolio.controllers;

import java.util.List;

public interface CRUD<T> {
//<T> Objeto generico se define al implementar
    
    public void crear(T objeto);
    public void editar(T objeto);
    public void eliminar(int id);
    
    //Obtener un solo registro por id
    public T obtenerId(int id);
    //Obtener todos los registros
    public List<T> obtener();
}
