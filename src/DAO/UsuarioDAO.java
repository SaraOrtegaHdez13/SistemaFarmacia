package DAO;

import Modelo.Usuario;
import java.util.List;

public interface UsuarioDAO {
    Usuario validar(int id, String password);
    boolean agregar(Usuario usuario);
    boolean modificar(Usuario usuario);
    boolean eliminar(int id);
    List<Usuario> obtenerUsuarios();
    Usuario obtenerPorId(int id);
    
}
