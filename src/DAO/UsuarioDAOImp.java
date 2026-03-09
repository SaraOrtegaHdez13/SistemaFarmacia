package DAO;

import java.sql.Connection;
import java.sql.*;
import java.sql.ResultSet;
import java.sql.SQLException;

import Modelo.Usuario;
import Util.Conexion;
import Util.PasswordUtils;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImp implements UsuarioDAO {

    @Override
    public Usuario validar(int id, String password) {

        String sql = "SELECT * FROM usuarios WHERE id=?";

        try (Connection conn = Conexion.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hash = rs.getString("password");
                if (PasswordUtils.verificar(password, hash)) {
                    Usuario u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setPuesto(rs.getString("puesto"));
                    u.setNombre(rs.getString("username"));
                    return u;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean agregar(Usuario usuario) {

        if (usuario.getPuesto().equals("Dueño") || usuario.getPuesto().equals("Gerente")) {
            String sqlCheck = "SELECT COUNT(*) FROM usuarios WHERE puesto=?";
            try (Connection conn = Conexion.getConnection(); PreparedStatement ps = conn.prepareStatement(sqlCheck)) {
                ps.setString(1, usuario.getPuesto());
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println("Ya existe un " + usuario.getPuesto());
                    return false;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call agregarUsuario(?, ?, ?, ?)}")) {

            cs.setInt(1, usuario.getId());
            cs.setString(2, usuario.getNombre());
            cs.setString(3, PasswordUtils.cifrar(usuario.getPassword()));
            cs.setString(4, usuario.getPuesto());

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call eliminarUsuario(?)}")) {

            cs.setInt(1, id);

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean modificar(Usuario usuario) {

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call modificarUsuario(?, ?, ?)}")) {

            cs.setInt(1, usuario.getId());

            cs.setString(2, usuario.getNombre());

            if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
                cs.setString(3, PasswordUtils.cifrar(usuario.getPassword()));
            } else {
                cs.setNull(3, java.sql.Types.VARCHAR);
            }

            return cs.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    @Override
    public List<Usuario> obtenerUsuarios() {

        List<Usuario> listaDeUsuarios = new ArrayList<>();

        try (Connection conn = Conexion.getConnection(); CallableStatement cs = conn.prepareCall("{call obtenerUsuarios()}"); ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("puesto")
                );

                listaDeUsuarios.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return listaDeUsuarios;

    }

    @Override
    public Usuario obtenerPorId(int id) {

        String sql = "SELECT * FROM usuarios WHERE id=?";

        try (Connection conn = Conexion.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setNombre(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setPuesto(rs.getString("puesto"));
                return u;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
