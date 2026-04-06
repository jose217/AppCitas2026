/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;


import Clases.Conexion;
import Clases.Rol;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC
 */
public class rolDAO {
    
    public List<Rol> listarRoles() {
        List<Rol> lista = new ArrayList<>();

        String sql = "SELECT idRol, codigo, descripcion FROM roles";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Rol rol = new Rol(
                    rs.getInt("idRol"),
                    rs.getString("codigo"),
                    rs.getString("descripcion")
                );
                lista.add(rol);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}
