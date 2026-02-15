/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.ConexionDB;
import interfaces.IProblemaDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Problema;

/**
 * @author Afgord
 */
public class ProblemaDAO implements IProblemaDAO {

  /**
   * Método booleano insertar
   *
   * @param problema Recibe como parámetro un problema
   * @return Devuelve true con nuevo problema insertado en tabla
   */
  @Override
  public boolean insertar(Problema problema) {
    // Primeramente creamos la consulta a la base de datos EcoActivistasDB
    String sql =
        "INSERT INTO Problema (fch_ini, fch_fin, estado, idCliente) " + "VALUES (?, ?, ?, ?)";
    // Ahora establecemos la conexión con la BD.  Esto lo haremos apoyándonos
    // con un try catch para manejar los errores SQL que pudieran surgir.
    try (Connection con = ConexionDB.getConnection()) {
      // Anido otro try para respetar jerarquía a la hora de manejar
      // errores SQL.  En este try agregamos el PreparedStatement
      try (PreparedStatement ps = con.prepareStatement(sql)) {

        // Ahora si manejamos la lógica para interactuar entre Java
        // y la BD
        ps.setDate(1, problema.getFchIni());
        ps.setDate(2, problema.getFchFin());
        ps.setString(3, problema.getEstado());
        ps.setInt(4, problema.getIdCliente());

        // retornamos la actualización de los datos a nuestra BD
        return ps.executeUpdate() > 0;
      }
      // Si existió algún error SQL, lo manejamos aquí.
    } catch (SQLException e) {
      System.err.println("Error al intentar agregar el nuevo problema: " + e.getMessage());
      return false;
    }
  }

  /**
   * Método de tipo Problema obtenerPorId
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @return Muestra en pantalla los datos del problema
   */
  @Override
  public Problema obtenerPorId(int idProblema) {
    String sql = "SELECT * FROM Problema WHERE " + "idProblema = ?";
    Problema problema = null;

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idProblema);
        try (ResultSet rs = ps.executeQuery()) {
          if (rs.next()) {
            problema = new Problema();
            problema.setIdProblema(rs.getInt("idProblema"));
            problema.setFchIni(rs.getDate("fch_ini"));
            problema.setFchFin(rs.getDate("fch_fin"));
            problema.setEstado(rs.getString("estado"));
            problema.setIdCliente(rs.getInt("idCliente"));
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al realizar la consulta del " + "problema: " + e.getSQLState());
    }
    return problema;
  }

  /**
   * Método de tipo List obtenerTodos
   *
   * @return Muestra en pantalla todos los problemas existentes
   */
  @Override
  public List<Problema> obtenerTodos() {
    String sql = "SELECT * FROM Problema";
    List<Problema> lista = new ArrayList<>();

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        try (ResultSet rs = ps.executeQuery()) {
          while (rs.next()) {
            Problema problema = new Problema();
            problema.setIdProblema(rs.getInt("idProblema"));
            problema.setFchIni(rs.getDate("fch_ini"));
            problema.setFchFin(rs.getDate("fch_fin"));
            problema.setEstado(rs.getString("estado"));
            problema.setIdCliente(rs.getInt("idCliente"));
            lista.add(problema);
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al obtener la lista de problemas: " + e.getMessage());
    }
    return lista;
  }

  /**
   * Método booleano actualizar
   *
   * @param problema Recibe como parámetro un problema
   * @return Devuelve true con problema existente actualizado
   */
  @Override
  public boolean actualizar(Problema problema) {
    String sql =
        "UPDATE Problema SET fch_ini = ?, fch_fin = ?, "
            + "estado = ?, idCliente = ? WHERE idProblema = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDate(1, problema.getFchIni());
        ps.setDate(2, problema.getFchFin());
        ps.setString(3, problema.getEstado());
        ps.setInt(4, problema.getIdCliente());
        ps.setInt(5, problema.getIdProblema());
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.err.println("Error al actualizar el problema: " + e.getMessage());
      return false;
    }
  }

  /**
   * Método booleano eliminar
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @return Devuelve true con problema eliminado.
   */
  @Override
  public boolean eliminar(int idProblema) {
    String sql = "DELETE * FROM Problema WHERE idProblema = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idProblema);
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException e) {
      System.out.println("Error al eliminar el problema: " + e.getMessage());
      return false;
    }
  }
}
