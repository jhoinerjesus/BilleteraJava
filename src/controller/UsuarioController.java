package controller;

import java.util.*;
import model.Usuario;
public class UsuarioController {
    
    private List<Usuario> listaUsuarios = new ArrayList<>();

    public UsuarioController(){
        
    }

    public void agregarUsuario(Usuario usuario){
        listaUsuarios.add(usuario);
    }

    public Usuario buscarUsuarioPorNumero(String numero){
        for (int i = 0; i < listaUsuarios.size();i++) {
            Usuario us = listaUsuarios.get(i);
            if (us.getNumeroCelular().equals(numero)) {
                return us;
            }
        }
        return null;
    }

    public Usuario iniciarSesion(String clave, String numero){
        for (int i = 0; i < listaUsuarios.size(); i++) {
            Usuario us = listaUsuarios.get(i);
            if((us.getContrasena().equals(clave)) && (us.getNumeroCelular().equals(numero))){
                return us;
            }
        }
        return null;
    }
}
