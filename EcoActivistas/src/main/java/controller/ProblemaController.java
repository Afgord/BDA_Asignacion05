/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package controller;

import dao.ProblemaDAO;
import interfaces.IProblemaDAO;
import java.sql.Date;
import java.util.Arrays;
import java.util.List;
import model.Problema;

/**
 * @author Afgord
 */
public class ProblemaController {

  private final IProblemaDAO problemaDAO;
  // Aquí definimos un arreglo de Strings para validar el dominio de valores que puede tener
  // el atributo "estado" (pendiente, concluido o cancelado).
  private final List<String> estadosValidos = Arrays.asList("pendiente", "concluido", "cancelado");

  // Constructor de clase ProblemaController()
  public ProblemaController() {
    this.problemaDAO = new ProblemaDAO();
  }

  /**
   * Método booleano agregarProblema
   *
   * @param fchIni Recibe como parámetro la fecha de inicio del problema
   * @param fchFin Recibe como parámetro la fecha de cierre del problema
   * @param estado Recibe como parámetro el estado actual del problema
   * @param idCliente Recibe como parámetro el ID del cliente que reportó el problema
   * @return Devuelve true si se agregó el problema de manera correcta al cumplir con las reglas de
   *     negocio
   */
  public boolean agregarProblema(Date fchIni, Date fchFin, String estado, int idCliente) {
    if (fchIni == null) {
      System.err.println("La fecha de inicio es obligatoria.");
      return false;
    }

    if (estado == null || !estadosValidos.contains(estado.toLowerCase())) {
      System.err.println("Estado invalido.  Debe ser pendiente, concluido o cancelado.");
      return false;
    }

    if (idCliente <= 0) {
      System.err.println("ID de problema invalido.");
      return false;
    }

    Problema problema = new Problema();
    problema.setFchIni(fchIni);
    problema.setFchFin(fchFin);
    problema.setEstado(estado.toLowerCase());
    problema.setIdCliente(idCliente);

    return problemaDAO.insertar(problema);
  }

  /**
   * Método de tipo Problema obtenerProblema
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @return Muestra en pantalla los datos de un problema según su ID si cumple con las reglas de
   *     negocio
   */
  public Problema obtenerProblema(int idProblema) {
    if (idProblema <= 0) {
      System.err.println("ID de problema invalido.");
      return null;
    }

    return problemaDAO.obtenerPorId(idProblema);
  }

  /**
   * Método de tipo List listarProblemas
   *
   * @return Muestra en pantalla todos los problemas existentes
   */
  public List<Problema> listarProblemas() {
    return problemaDAO.obtenerTodos();
  }

  /**
   * Método booleano actualizarProblema
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @param fchIni Recibe como parámetro la fecha de inicio de un problema existente
   * @param fchFin Recibe como parámetro la fecha de cierre de un problema existente
   * @param estado Recibe como parámetro el estado actual de un problema existente
   * @param idCliente Recibe como parámetro el ID del cliente que reportó el problema
   * @return Devuelve true si se actualizó el problema de manera correcta al cumplir con las reglas
   *     de negocio
   */
  public boolean actualizarProblema(
      int idProblema, Date fchIni, Date fchFin, String estado, int idCliente) {
    if (idProblema <= 0) {
      System.err.println("ID de problema invalido.");
      return false;
    }

    if (fchIni == null) {
      System.err.println("La fecha de inicio es obligatoria.");
      return false;
    }

    if (estado == null || !estadosValidos.contains(estado.toLowerCase())) {
      System.err.println("Estado no valido. El estado debe ser pendiente, concluido o cancelado.");
      return false;
    }

    if (idCliente <= 0) {
      System.err.println("ID de cliente invalido.");
      return false;
    }

    Problema problema = new Problema();
    problema.setIdProblema(idProblema);
    problema.setFchIni(fchIni);
    problema.setFchFin(fchFin);
    problema.setEstado(estado.toLowerCase());
    problema.setIdCliente(idCliente);
    return problemaDAO.actualizar(problema);
  }

  /**
   * Método booleano eliminarProblema
   *
   * @param idProblema Recibe como parámetro el ID de un problema existente
   * @return Devuelve true si se eliminó el problema solicitado al cumplir con las reglas de negocio
   */
  public boolean eliminarProblema(int idProblema) {
    if (idProblema <= 0) {
      System.err.println("ID de problema invalido.");
      return false;
    }

    return problemaDAO.eliminar(idProblema);
  }
}