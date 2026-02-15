/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.ConexionDB;
import interfaces.IClienteDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cliente;

/**
 * @author Afgord
 */
public class ClienteDAO implements IClienteDAO {

  // Aquí desarrollamos la lógica de consultas hacia la base de datos desde JAVA.
  // Hacemos uso de los métodos implementados de la interfaz IClienteDAO.

  /**
   * Método booleano insertar(Cliente cliente)
   *
   * @param cliente Recibe de entrada un objeto del Modelo Cliente
   * @return Regresa true con nuevo cliente dado de alta en la BD.
   */
  @Override
  public boolean insertar(Cliente cliente) {
    String sql = "INSERT INTO Cliente (nombre, direccion, telefonos) " + "VALUES (?, ?, ?)";

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getDireccion());
        ps.setString(3, cliente.getTelefonos());
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException ex) {
      System.err.println("Error al insertar el cliente: " + ex.getMessage());
      return false;
    }
  }

  /**
   * Método obtenerPorID(int idCliente)
   *
   * @param idCliente Recibe de entrada el ID de un cliente existente
   * @return Muestra en pantalla los datos del cliente existente
   */
  @Override
  public Cliente obtenerPorID(int idCliente) {
    String sql = "SELECT * FROM Cliente WHERE idCliente = ?";
    Cliente cliente = null;

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idCliente);
        try (ResultSet rs = ps.executeQuery()) {
          if (rs.next()) {
            cliente = new Cliente();
            cliente.setIdCliente(rs.getInt("idCliente"));
            cliente.setNombre(rs.getString("nombre"));
            cliente.setDireccion(rs.getString("direccion"));
            cliente.setTelefonos(rs.getString("telefonos"));
          }
        }
      }
    } catch (SQLException ex) {
      System.err.println("Error al obtener el cliente por el ID: " + ex.getMessage());
    }
    return cliente;
  }

  /**
   * Método obtenerTodos() de tipo List
   *
   * @return Muestra en pantalla una lista con todos los clientes existentes
   */
  @Override
  public List<Cliente> obtenerTodos() {
    String sql = "SELECT * FROM Cliente";
    List<Cliente> lista = new ArrayList<>();

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        try (ResultSet rs = ps.executeQuery()) {
          while (rs.next()) {
            Cliente cliente = new Cliente();
            cliente.setIdCliente(rs.getInt("idCliente"));
            cliente.setNombre(rs.getString("nombre"));
            cliente.setDireccion(rs.getString("direccion"));
            cliente.setTelefonos(rs.getString("telefonos"));
            lista.add(cliente);
          }
        }
      }
    } catch (SQLException ex) {
      System.err.println("Error al obtener todos los clientes: " + ex.getMessage());
    }
    return lista;
  }

  /**
   * Método boolean actualizar(Cliente cliente)
   *
   * @param cliente Recibe un parámetro de tipo cliente
   * @return Muestra true con cliente existente actualizado.
   */
  @Override
  public boolean actualizar(Cliente cliente) {
    String sql =
        "UPDATE Cliente SET nombre = ?, direccion = ?, telefonos = ? " + "WHERE idCliente = ?";
    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, cliente.getNombre());
        ps.setString(2, cliente.getDireccion());
        ps.setString(3, cliente.getTelefonos());
        ps.setInt(4, cliente.getIdCliente());

        return ps.executeUpdate() > 0;
      }
    } catch (SQLException ex) {
      System.err.println("Error al actualizar el cliente con ID: " + ex.getMessage());
      return false;
    }
  }

  /**
   * Método boolean eliminar(int idCliente)
   *
   * @param idCliente Recibe como parámetro el ID del cliente
   * @return Muestra true con cliente existente eliminado.
   */
  @Override
  public boolean eliminar(int idCliente) {
    String sql = "DELETE FROM Cliente WHERE idCliente = ?";

    try (Connection con = ConexionDB.getConnection()) {
      try (PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, idCliente);
        return ps.executeUpdate() > 0;
      }
    } catch (SQLException ex) {
      System.err.println("Error al eliminar el cliente con ID: " + ex.getMessage());
      return false;
    }
  }
}
