/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package dao;

import config.ConexionDB;
import interfaces.IProblemaActivistaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ProblemaActivista;

/**
 * @author Afgord
 */
public class ProblemaActivistaDAO implements IProblemaActivistaDAO {

  /**
   * Método booleano insertar
   *
   * @param relacion Recibe como parámetro la relación entre un problema y un activista
   * @return Devuelve true cuando se establece la nueva relación
   */
  @Override
  public boolean insertar(ProblemaActivista relacion) {
    String sql = "INSERT INTO ProblemaActivista (idProblema, idActivista) " + "VALUES (?, ?)";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, relacion.getIdProblema());
        ps.setInt(2, relacion.getIdProblema());
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println("Error al insertar un nuevo problema al activista: " + e.getMessage());
      return false;
    }
  }

  /**
   * Método de tipo List obtenerPorProblema
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @return Muestra en pantalla todos los activistas que tienen relación con el problema
   */
  @Override
  public List<ProblemaActivista> obtenerPorProblema(int idProblema) {
    String sql = "SELECT * FROM Problema_Activista WHERE idProblema = ?";
    List<ProblemaActivista> lista = new ArrayList<>();
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idProblema);
        try (ResultSet rs = ps.executeQuery()) {
          while (rs.next()) {
            ProblemaActivista relacion = new ProblemaActivista();
            relacion.setIdProblema(rs.getInt("idProblema"));
            relacion.setIdActivista(rs.getInt("idActivista"));
            lista.add(relacion);
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al consultar el problema " + e.getMessage());
    }
    return lista;
  }

  /**
   * Método de tipo List obtenerPorActivista
   *
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @return Muestra en pantalla todos los problemas que tienen relación con el activista
   */
  @Override
  public List<ProblemaActivista> obtenerPorActivista(int idActivista) {
    String sql = "SELECT * FROM Problema_Activista WHERE idActivista = ?";
    List<ProblemaActivista> lista = new ArrayList<>();
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idActivista);
        try (ResultSet rs = ps.executeQuery()) {
          while (rs.next()) {
            ProblemaActivista relacion = new ProblemaActivista();
            relacion.setIdProblema(rs.getInt("idProblema"));
            relacion.setIdActivista(rs.getInt("idActivista"));
            lista.add(relacion);
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al consultar al activista: " + e.getMessage());
    }
    return lista;
  }

  /**
   * Método booleano eliminar
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @return Devuelve true con la eliminación de la relación entre un problema y un activista
   */
  @Override
  public boolean eliminar(int idProblema, int idActivista) {
    String sql = "DELETE FROM Problema_Activista WHERE idProblema = ? AND idActivista = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idProblema);
        ps.setInt(2, idActivista);
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println(
          "Error al eliminar el problema atendido por el activista: " + e.getMessage());
      return false;
    }
  }
}
