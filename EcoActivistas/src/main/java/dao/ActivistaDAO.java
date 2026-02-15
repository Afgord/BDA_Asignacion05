/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.ConexionDB;
import interfaces.IActivistaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Activista;

/**
 * @author Afgord
 */
public class ActivistaDAO implements IActivistaDAO {

  /**
   * Método boolean insertar
   *
   * @param activista Recibe como parámetro un objeto de tipo activista
   * @return Devuelve true con nuevo activista insertado en la tabla
   */
  @Override
  public boolean insertar(Activista activista) {
    String sql = "INSERT INTO Activista (nombre, telefono, fchIngreso) VALUES " + "(?, ?, ?)";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, activista.getNombre());
        ps.setString(2, activista.getTelefono());
        ps.setDate(3, activista.getFchIngreso());
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println("Error al insertar nuevo activista: " + e.getMessage());
      return false;
    }
  }

  /**
   * Método de tipo Activista obtenerPorId
   *
   * @param idActivista Recibe como parámetro el ID del activista
   * @return Muestra en pantalla los datos del activista existente
   */
  @Override
  public Activista obtenerPorId(int idActivista) {
    String sql = "SELECT * FROM Activista WHERE idActivista = ?";
    Activista activista = null;
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idActivista);
        try (ResultSet rs = ps.executeQuery()) {
          if (rs.next()) {
            activista = new Activista();
            activista.setIdActivista(rs.getInt("idActivista"));
            activista.setNombre(rs.getString("nombre"));
            activista.setTelefono(rs.getString("telefono"));
            activista.setFchIngreso(rs.getDate("fchIngreso"));
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al consultar los datos del activista: " + e.getMessage());
    }
    return activista;
  }

  /**
   * Método de tipo Lista obtenerTodos
   *
   * @return Muestra en pantalla todos los activistas existentes
   */
  @Override
  public List<Activista> obtenerTodos() {
    String sql = "Select * FROM Activista";
    List<Activista> lista = new ArrayList<>();
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        try (ResultSet rs = ps.executeQuery()) {
          while (rs.next()) {
            Activista activista = new Activista();
            activista.setIdActivista(rs.getInt("idActivista"));
            activista.setNombre(rs.getString("nombre"));
            activista.setTelefono(rs.getString("telefono"));
            activista.setFchIngreso(rs.getDate("fchIngreso"));
            lista.add(activista);
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al consultar el activista: " + e.getMessage());
    }
    return lista;
  }

  /**
   * Método booleano actualizar
   *
   * @param activista Recibe como parámetro un activista
   * @return Devuelve true al actualizar un activista existente
   */
  @Override
  public boolean actualizar(Activista activista) {
    String sql =
        "UPDATE Activista SET nombre = ?, telefono = ?, fchIngreso = ? " + "WHERE idActivista = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, activista.getNombre());
        ps.setString(2, activista.getTelefono());
        ps.setDate(3, activista.getFchIngreso());
        ps.setInt(4, activista.getIdActivista());

        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println("Error al actualizar al activista: " + e.getMessage());
      return false;
    }
  }

  /**
   * Método booleano eliminar
   *
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @return Devuelve true con activista existente eliminado
   */
  @Override
  public boolean eliminar(int idActivista) {
    String sql = "DELETE FROM Activista WHERE idActivista = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idActivista);
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println("Error al eliminar al activista: " + e.getMessage());
      return false;
    }
  }
}
