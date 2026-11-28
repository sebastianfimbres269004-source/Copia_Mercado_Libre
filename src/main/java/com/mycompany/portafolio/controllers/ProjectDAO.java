package com.mycompany.portafolio.controllers;

import com.mycompany.portafolio.entidades.Project;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ProjectDAO implements CRUD<Project>{
    

    @Override
    public void crear(Project objeto) {
        
        try(Connection con = Conexion.getConexion()){
            
            String query = "INSERT INTO project "
                    + "(img,titulo,detalle,enlace) VALUES (?,?,?,?)";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, objeto.getImg());
            ps.setString(2, objeto.getTitulo());
            ps.setString(3, objeto.getDetalle());
            ps.setString(4, objeto.getEnlace());
            
            ps.execute();
            
        } catch (SQLException ex) {
            System.getLogger(ProjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
    }

    @Override
    public void editar(Project objeto) {
        
        try(Connection con = Conexion.getConexion()){
            
            String query = "UPDATE project "
                    + " SET img=?,titulo=?,detalle=?,enlace=?"
                    + " WHERE id=?";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, objeto.getImg());
            ps.setString(2, objeto.getTitulo());
            ps.setString(3, objeto.getDetalle());
            ps.setString(4, objeto.getEnlace());
            ps.setInt(5, objeto.getId());
            
            ps.execute();
            
        } catch (SQLException ex) {
            System.getLogger(ProjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public void eliminar(int id) {
         
        try(Connection con = Conexion.getConexion()){
            
            String query = "DELETE FROM project "
                    + " WHERE id=?";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);
            
            ps.execute();
            
        } catch (SQLException ex) {
            System.getLogger(ProjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    @Override
    public Project obtenerId(int id) {
    
        Project proyecto = new Project();
        
        try(Connection con = Conexion.getConexion()){
            
            String query = "SELECT * FROM project WHERE id = ?";
            
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                proyecto.setId(rs.getInt("id"));
                proyecto.setTitulo(rs.getString("titulo"));
                proyecto.setDetalle(rs.getString("detalle"));
                proyecto.setEnlace(rs.getString("enlace"));
                proyecto.setImg(rs.getString("img"));
               
            }
            
        } catch (SQLException ex) {
            System.getLogger(ProjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return proyecto;
    }

    @Override
    public List<Project> obtener() {
        List<Project> proyectos = new ArrayList<>();
        
        try(Connection con = Conexion.getConexion()){
            
            String query = "SELECT * FROM project ";
            
            PreparedStatement ps = con.prepareStatement(query);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Project proyecto = new Project();
                proyecto.setId(rs.getInt("id"));
                proyecto.setTitulo(rs.getString("titulo"));
                proyecto.setDetalle(rs.getString("detalle"));
                proyecto.setEnlace(rs.getString("enlace"));
                proyecto.setImg(rs.getString("img"));
                proyectos.add(proyecto);
            }
            
        } catch (SQLException ex) {
            System.getLogger(ProjectDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        return proyectos;
    }
    
}
