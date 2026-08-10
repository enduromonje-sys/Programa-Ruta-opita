package com.mycompany.prueba.dao;

import com.mycompany.prueba.conexion.ConexionBD;
import com.mycompany.prueba.modelo.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ==========================================
    // GUARDAR USUARIO
    // ==========================================
    public void guardar(Usuario usuario) {

        String sql = "INSERT INTO usuarios (nombre, clave) VALUES (?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getClave());

            ps.executeUpdate();

            System.out.println("Usuario guardado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
        }
    }

    // ==========================================
    // LISTAR TODOS LOS USUARIOS
    // ==========================================
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT nombre, clave FROM usuarios";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario(
                        rs.getString("nombre"),
                        rs.getString("clave")
                );

                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }

        return lista;
    }

    // ==========================================
    // BUSCAR USUARIO POR NOMBRE
    // ==========================================
    public Usuario buscarPorNombre(String nombre) {

        String sql = "SELECT nombre, clave FROM usuarios WHERE nombre = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Usuario(
                        rs.getString("nombre"),
                        rs.getString("clave")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }

        return null;
    }

    // ==========================================
    // ACTUALIZAR USUARIO
    // ==========================================
    public void actualizar(String nombreAnterior, Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre = ?, clave = ? WHERE nombre = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getClave());
            ps.setString(3, nombreAnterior);

            ps.executeUpdate();

            System.out.println("Usuario actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
        }
    }

    // ==========================================
    // ELIMINAR USUARIO
    // ==========================================
    public void eliminar(String nombre) {

        String sql = "DELETE FROM usuarios WHERE nombre = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            ps.executeUpdate();

            System.out.println("Usuario eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
    }
}