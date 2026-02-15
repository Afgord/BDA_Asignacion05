/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import model.Activista;

/**
 * @author Afgord
 */
public interface IActivistaDAO {

  // Creamos los métodos CRUD que implementaremos en la clase ActivistaDAO

  // CREATE de un nuevo activista
  boolean insertar(Activista activista);

  // READ de un activista por su ID
  Activista obtenerPorId(int idActivista);

  // READ de todos los activistas
  List<Activista> obtenerTodos();

  // UPDATE de un activista existente
  boolean actualizar(Activista activista);

  // DELETE de un activista existente por su ID
  boolean eliminar(int idActivista);
}
