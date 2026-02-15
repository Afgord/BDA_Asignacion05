/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import model.Problema;

/**
 * @author Afgord
 */
public interface IProblemaDAO {

  // Creamos los métodos CRUD que implementaremos en la clase ProblemaDAO

  // CREATE un nuevo problema
  boolean insertar(Problema problema);

  // READ un problema existente por su ID
  Problema obtenerPorId(int idProblema);

  // READ de todos los problemas existentes.
  List<Problema> obtenerTodos();

  // UPDATE de un problema existente
  boolean actualizar(Problema problema);

  // DELETE de un problema existente por su ID
  boolean eliminar(int idProblema);
}
