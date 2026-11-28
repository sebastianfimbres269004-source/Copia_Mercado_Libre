package com.mycompany.portafolio.controllers;

import com.mycompany.portafolio.entidades.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    
    public Usuario validar(String usuario, String password) {
        Usuario user = null;
        
        try (Connection con = Conexion.getConexion()) {
            // La comparación de contraseña cifrada se hace directo en la consulta
            String query = "SELECT id, nombre, usuario, perfil FROM usuarios WHERE usuario = ? AND password = MD5(?)";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, usuario);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                user = new Usuario();
                user.setId(rs.getInt("id"));
                user.setNombre(rs.getString("nombre"));
                user.setUsuario(rs.getString("usuario"));
                user.setPerfil(rs.getString("perfil"));
            }
        } catch (SQLException ex) {
            System.getLogger(UsuarioDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return user; // Retorna el objeto si es correcto, o null si falló
    }
}