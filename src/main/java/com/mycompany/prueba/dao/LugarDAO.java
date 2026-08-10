package com.mycompany.prueba.dao;

import com.mycompany.prueba.conexion.ConexionBD;
import com.mycompany.prueba.modelo.Lugar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LugarDAO {

    // ==========================================
    // LISTAR TODOS LOS LUGARES
    // ==========================================
    public List<Lugar> listar() {

        List<Lugar> lista = new ArrayList<>();

        String sql = "SELECT * FROM lugares";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Lugar lugar = new Lugar(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("municipio"),
                    rs.getString("categoria"),
                    rs.getString("descripcion")
                );

                lista.add(lugar);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar lugares: " + e.getMessage());
        }

        return lista;
    }


    // ==========================================
    // BUSCAR LUGAR POR ID
    // ==========================================
    public Lugar buscarPorId(int id) {

        String sql = "SELECT * FROM lugares WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Lugar(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("municipio"),
                        rs.getString("categoria"),
                        rs.getString("descripcion")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar lugar: " + e.getMessage());
        }

        return null;
    }


    // ==========================================
    // GUARDAR LUGAR
    // ==========================================
    public void guardar(Lugar lugar) {

        String sql = "INSERT INTO lugares "
                   + "(nombre, municipio, categoria, descripcion) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, lugar.getNombre());
            ps.setString(2, lugar.getMunicipio());
            ps.setString(3, lugar.getCategoria());
            ps.setString(4, lugar.getDescripcion());

            ps.executeUpdate();

            System.out.println("Lugar guardado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al guardar lugar: " + e.getMessage());
        }
    }


    // ==========================================
    // ACTUALIZAR LUGAR
    // ==========================================
    public void actualizar(Lugar lugar) {

        String sql = "UPDATE lugares SET "
                   + "nombre = ?, "
                   + "municipio = ?, "
                   + "categoria = ?, "
                   + "descripcion = ? "
                   + "WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, lugar.getNombre());
            ps.setString(2, lugar.getMunicipio());
            ps.setString(3, lugar.getCategoria());
            ps.setString(4, lugar.getDescripcion());
            ps.setInt(5, lugar.getId());

            ps.executeUpdate();

            System.out.println("Lugar actualizado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar lugar: " + e.getMessage());
        }
    }


    // ==========================================
    // ELIMINAR LUGAR
    // ==========================================
    public void eliminar(int id) {

        String sql = "DELETE FROM lugares WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Lugar eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar lugar: " + e.getMessage());
        }
    }
}