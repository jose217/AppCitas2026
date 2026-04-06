/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Clases.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import Clases.Usuario;

/**
 *
 * @author PC
 */
public class UsuarioDAO {

    public boolean insertarUsuario(Usuario usuario) {
        String sql = "INSERT INTO usuarios (correo, nombres, apellidos, pwd, idRol, edad) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getCorreo());
            ps.setString(2, usuario.getNombres());
            ps.setString(3, usuario.getApellidos());
            ps.setString(4, usuario.getPwd());
            ps.setInt(5, usuario.getRolID());
            ps.setInt(6, usuario.getEdad());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Usuario buscarPorCorreo(String correo) {
        System.out.println("\n\ncorreo a buscar: " + correo);
        String sql = "SELECT distinct idUsuario, correo, nombres, apellidos, pwd, idRol, edad FROM usuarios WHERE correo = ?";

        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, correo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setId(rs.getInt("idUsuario"));
                    usuario.setCorreo(rs.getString("correo"));
                    usuario.setNombres(rs.getString("nombres"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setPwd(rs.getString("pwd"));
                    usuario.setRolID(rs.getInt("idRol"));
                    return usuario;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}
