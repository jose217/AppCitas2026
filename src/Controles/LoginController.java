/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controles;

import Clases.Usuario;
import DAO.UsuarioDAO;
import org.mindrot.jbcrypt.BCrypt;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 *
 * @author PC
 */
public class LoginController {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario login(String correo, String passwordIngresada) {
        System.out.print("login  : "+ correo +" // " + passwordIngresada);
        if (correo == null || correo.trim().isEmpty()
                || passwordIngresada == null || passwordIngresada.trim().isEmpty()) {
            return null;
        }

        Usuario usuario = usuarioDAO.buscarPorCorreo(correo);

        if (usuario == null) {
            return null;
        }

        boolean passwordValida = BCrypt.checkpw(passwordIngresada, usuario.getPwd());

        if (passwordValida) {
            try{
                //ObjectMapper om = new ObjectMapper();
                System.out.print("usuario "+ usuario.getCorreo());
            }catch(Exception e){
                System.err.print("error: "+e);
            }
            SesionController.usuarioActual = usuario;
            return usuario;
        }

        return null;
    }

    public UsuarioDAO getUsuarioDAO() {
        return usuarioDAO;
    }

    public void setUsuarioDAO(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }   
}
