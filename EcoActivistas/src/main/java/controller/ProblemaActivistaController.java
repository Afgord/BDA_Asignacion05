/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import dao.ProblemaActivistaDAO;
import interfaces.IProblemaActivistaDAO;
import java.util.List;
import model.ProblemaActivista;

/**
 * @author Afgord
 */
public class ProblemaActivistaController {

  // Creamos el objeto paDAO de tipo IProblemaActivistaDAO
  private final IProblemaActivistaDAO paDAO;

  // Constructor de la clase ProblemaActivistaController
  public ProblemaActivistaController() {
    this.paDAO = new ProblemaActivistaDAO();
  }

  /**
   * Método boolean asignarActivista
   *
   * @param idProblema Recibe como parámetro el ID de un problema
   * @param idActivista Recibe como parámetro el ID de un activista
   * @return Devuelve true si se estableció la relación entre un problema y un activista al cumplir
   *     con las reglas de negocio
   */
  public boolean asignarActivista(int idProblema, int idActivista) {
    if (idProblema <= 0 || idActivista <= 0) {
      System.err.println("ID de problema o ID de activista invalido.");
      return false;
    }

    ProblemaActivista relacion = new ProblemaActivista();
    relacion.setIdProblema(idProblema);
    relacion.setIdActivista(idActivista);
    return paDAO.insertar(relacion);
  }

  /**
   * Método de tipo List obtenerPorProblema
   *
   * @param idProblema Recibe como parámetro el ID de un problema
   * @return Muestra en pantalla los activistas relacionados con un problema al cumplir con las
   *     reglas de negocio
   */
  public List<ProblemaActivista> obtenerPorProblema(int idProblema) {
    if (idProblema <= 0) {
      System.err.println("ID de problema invalido.");
      return null;
    }

    return paDAO.obtenerPorProblema(idProblema);
  }

  /**
   * Método de tipo List obtenerPorActivista
   *
   * @param idActivista Recibe como parámetro el ID de un activista
   * @return Muestra en pantalla los problemas relacionados con un activista al cumplir con las
   *     reglas de negocio
   */
  public List<ProblemaActivista> obtenerPorActivista(int idActivista) {
    if (idActivista <= 0) {
      System.err.println("ID de activista invalido.");
      return null;
    }
    return paDAO.obtenerPorActivista(idActivista);
  }

  /**
   * Método booleano eliminarAsignacion
   *
   * @param idProblema Recibe como parámetro el ID de un problema
   * @param idActivista Recibe como parámetro el ID de un activista
   * @return Devuelve true si se eliminó la relación entre un problema y un activista al cumplir las
   *     reglas de negocio
   */
  public boolean eliminarAsignacion(int idProblema, int idActivista) {
    if (idProblema <= 0 || idActivista <= 0) {
      System.err.println("ID de problema o ID de activista invalido.");
      return false;
    }

    return paDAO.eliminar(idProblema, idActivista);
  }
}