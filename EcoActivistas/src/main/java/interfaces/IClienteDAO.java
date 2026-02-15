/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import model.Cliente;

/**
 * @author Afgord
 */
public interface IClienteDAO {

  // Creamos los métodos CRUD que implementaremos en la clase ClienteDAO

  // Create nuevo cliente
  boolean insertar(Cliente cliente);

  // READ de un cliente por su ID
  Cliente obtenerPorID(int idCliente);

  // READ de todos los clientes
  List<Cliente> obtenerTodos();

  // UPDATE de un cliente existente
  boolean actualizar(Cliente cliente);

  // DELETE de un cliente existente
  boolean eliminar(int idCliente);
}
