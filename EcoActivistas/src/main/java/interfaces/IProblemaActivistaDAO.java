/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import java.util.List;
import model.ProblemaActivista;

/**
 * @author Afgord
 */
public interface IProblemaActivistaDAO {

  // Creamos los métodos CRUD que implementaremos en la clase ProblemaActivistaDAO

  // CREATE de una nueva relación entre un problema y un activista
  boolean insertar(ProblemaActivista relacion);

  // READ de un problema por su ID
  List<ProblemaActivista> obtenerPorProblema(int idProblema);

  // READ de un activista  por su ID
  List<ProblemaActivista> obtenerPorActivista(int idActivista);

  // DELETE de la relación entre un problema y un activista
  boolean eliminar(int idProblema, int idActivista);
}
