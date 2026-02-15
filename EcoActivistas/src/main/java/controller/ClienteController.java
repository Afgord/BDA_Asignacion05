/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import dao.ClienteDAO;
import interfaces.IClienteDAO;
import java.util.List;
import model.Cliente;

/**
 * @author Afgord
 */
public class ClienteController {

  // Creamos el objeto clienteDAO de tipo IClienteDAO
  private final IClienteDAO clienteDAO;

  // Constructor del objeto ClienteController
  public ClienteController() {
    this.clienteDAO = new ClienteDAO();
  }

  /**
   * Método booleano agregarCliente
   *
   * @param nombre Recibe como parámetro el nombre del cliente
   * @param direccion Recibe como parámetro la dirección del cliente
   * @param telefonos Recibe como parámetro los teléfonos del cliente
   * @return Devuelve true con el nuevo cliente tipo ClienteDAO al cumplir con las reglas de negocio
   *     para su creación.
   */
  public boolean agregarCliente(String nombre, String direccion, String telefonos) {
    if (nombre == null || nombre.trim().isEmpty()) {
      System.err.println("El nombre del cliente no puede estar vacio");
      return false;
    }

    if (direccion == null) direccion = "";
    if (telefonos == null) telefonos = "";

    Cliente cliente = new Cliente();
    cliente.setNombre(nombre.trim());
    cliente.setDireccion(direccion.trim());
    cliente.setTelefonos(telefonos.trim());

    return clienteDAO.insertar(cliente);
  }

  /**
   * Método de tipo Cliente obtenerCliente
   *
   * @param idCliente
   * @return Devuelve el cliente si la búsqueda cumplió con las reglas de negocio
   */
  public Cliente obtenerCliente(int idCliente) {
    if (idCliente <= 0) {
      System.err.println("ID de cliente inválido");
      return null;
    }
    return clienteDAO.obtenerPorID(idCliente);
  }

  /**
   * Método de tipo List listarClientes
   *
   * @return Devuelve la lista de todos los clientes
   */
  public List<Cliente> listarClientes() {
    return clienteDAO.obtenerTodos();
  }

  /**
   * Método booleano actualizarCliente
   *
   * @param idCliente Recibe como parámetro el ID de un cliente existente
   * @param nombre Recibe como parámetro el nombre de un cliente existente
   * @param direccion Recibe como parámetro la dirección de un cliente existente
   * @param telefonos Recibe como parámetro los teléfonos de un cliente existente
   * @return Devuelve true si la actualización del cliente fue correcta al cumplir con las reglas
   *     del negocio.
   */
  public boolean actualizarCliente(
      int idCliente, String nombre, String direccion, String telefonos) {
    if (idCliente <= 0) {
      System.err.println("ID de cliente inválido");
      return false;
    }

    if (nombre == null || nombre.trim().isEmpty()) {
      System.err.println("El nombre del cliente no puede estar vacio.");
      return false;
    }

    if (direccion == null) direccion = "";
    if (telefonos == null) telefonos = "";

    Cliente cliente = new Cliente();
    cliente.setIdCliente(idCliente);
    cliente.setNombre(nombre);
    cliente.setDireccion(direccion);
    cliente.setTelefonos(telefonos);
    return clienteDAO.actualizar(cliente);
  }

  /**
   * Método booleano eliminarCliente
   *
   * @param idCliente Recibe como parámetro el ID de un cliente existente
   * @return Devuelve true si la eliminación del cliente fue correcta al cumplir con las reglas del
   *     negocio
   */
  public boolean eliminarCliente(int idCliente) {
    if (idCliente <= 0) {
      System.err.println("ID de cliente invalido.");
      return false;
    }
    return clienteDAO.eliminar(idCliente);
  }
}