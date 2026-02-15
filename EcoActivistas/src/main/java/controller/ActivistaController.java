/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import dao.ActivistaDAO;
import interfaces.IActivistaDAO;
import java.sql.Date;
import java.util.List;
import model.Activista;

/**
 * @author Afgord
 */
public class ActivistaController {
  // Creamos el objeto activistaDAO de tipo IActivistaDAO
  private final IActivistaDAO activistaDAO;

  // Constructor de la clase ActivistaController
  public ActivistaController() {
    this.activistaDAO = new ActivistaDAO();
  }

  /**
   * Método booleano agregarActivistas
   *
   * @param nombre Recibe como parámetro el nombre de un activista
   * @param telefono Recibe como parámetro el teléfono de un activista
   * @param fchIngreso Recibe como parámetro la fecha de ingreso de un activista
   * @return Devuelve true si la creación del nuevo activista fue correcta al cumplir con las reglas
   *     de negocio
   */
  public boolean agregarActivista(String nombre, String telefono, Date fchIngreso) {
    if (nombre == null || nombre.trim().isEmpty()) {
      System.err.println("El nombre del activista no puede estar vacio");
      return false;
    }

    if (telefono == null) telefono = "";

    if (fchIngreso == null) {
      System.err.println("La fecha de ingreso es obligatoria.");
      return false;
    }

    Activista activista = new Activista();
    activista.setNombre(nombre.trim());
    activista.setTelefono(telefono.trim());
    activista.setFchIngreso(fchIngreso);
    return activistaDAO.insertar(activista);
  }

  /**
   * Método obtenerActivista
   *
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @return Muestra en pantalla los datos del activista si la consulta cumplió con las reglas del
   *     negocio
   */
  public Activista obtenerActivista(int idActivista) {
    if (idActivista <= 0) {
      System.err.println("ID de activista inválido.");
      return null;
    }
    return activistaDAO.obtenerPorId(idActivista);
  }

  /**
   * Método de tipo List listarActivistas
   *
   * @return Muestra en pantalla la lista de todos los activistas existentes
   */
  public List<Activista> listarActivistas() {
    return activistaDAO.obtenerTodos();
  }

  /**
   * Método actualizarActivista
   *
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @param nombre Recibe como parámetro el nombre de un activista existente
   * @param telefono Recibe como parámetro el teléfono de un activista existente
   * @param fchIngreso Recibe como parámetro la fecha de ingreso de un activista existente
   * @return Devuelve true si la actualización del activista fue correcta al cumplir con las reglas
   *     de negocio
   */
  public boolean actualizarActivista(
      int idActivista, String nombre, String telefono, Date fchIngreso) {
    if (idActivista <= 0) {
      System.err.println("ID de activista invalido.");
      return false;
    }

    if (nombre == null) {
      System.err.println("El nombre del activista no puede estar vacio.");
      return false;
    }

    if (telefono == null) telefono = "";

    if (fchIngreso == null) {
      System.err.println("La fecha de ingreso es obligatoria.");
      return false;
    }

    Activista activista = new Activista();
    activista.setIdActivista(idActivista);
    activista.setNombre(nombre.trim());
    activista.setTelefono(telefono.trim());
    activista.setFchIngreso(fchIngreso);
    return activistaDAO.actualizar(activista);
  }

  /**
   * Método booleano eliminarActivista
   *
   * @param idActivista Recibe como parámetro el ID de un activista existente
   * @return Devuelve true si la eliminación del activista fue correcta al cumplir con las reglas de
   *     negocio
   */
  public boolean eliminarActivista(int idActivista) {
    if (idActivista <= 0) {
      System.err.println("ID de activista inválido");
      return false;
    }
    return activistaDAO.eliminar(idActivista);
  }
}