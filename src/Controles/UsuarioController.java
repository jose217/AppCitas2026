/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controles;

import Clases.Usuario;
import DAO.UsuarioDAO;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author PC
 */
public class UsuarioController {

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public String registrarUsuario(String correo, String nombres, String apellidos,
            String contra, String contraConfirm, int rolSeleccionado, int edad) {

        if (rolSeleccionado == 0 || correo.trim().isEmpty() || nombres.trim().isEmpty()
                || apellidos.trim().isEmpty() || contra.trim().isEmpty() || contraConfirm.trim().isEmpty()) {
            return "Por favor, llene todos los campos y seleccione un rol.";
        }

        if (!contra.equals(contraConfirm)) {
            return "Las contraseñas no coinciden.";
        }

        Usuario usuario = new Usuario();
        usuario.setCorreo(correo);
        usuario.setNombres(nombres);
        usuario.setApellidos(apellidos);
        String hash = BCrypt.hashpw(contra, BCrypt.gensalt());
        usuario.setPwd(hash);
        usuario.setRolID(rolSeleccionado);
        usuario.setEdad(edad);

        boolean insertado = usuarioDAO.insertarUsuario(usuario);

        if (insertado) {
            return "OK";
        } else {
            return "No se pudo registrar el usuario.";
        }
    }

    public UsuarioDAO getUsuarioDAO() {
        return usuarioDAO;
    }

    public void setUsuarioDAO(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

}
