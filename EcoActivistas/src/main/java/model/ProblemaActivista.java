/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * @author Afgord
 */
public class ProblemaActivista {

  // Definimos los atributos de nuestra clase ProblemaActivista.
  private int idProblema;
  private int idActivista;

  // Constructor vacío
  public ProblemaActivista() {}

  // Constructor de la clase ProblemaActivista con todos sus atributos
  public ProblemaActivista(int idProblema, int idActivista) {
    this.idProblema = idProblema;
    this.idActivista = idActivista;
  }

  /**
   * Método getIdProblema
   *
   * @return idProblema Regresa el ID del problema
   */
  public int getIdProblema() {
    return idProblema;
  }

  /**
   * Método setIdProblema
   *
   * @param idProblema Recibe el ID del problema
   */
  public void setIdProblema(int idProblema) {
    this.idProblema = idProblema;
  }

  /**
   * Método getIdActivista
   *
   * @return idActivista Regresa el ID del activista que atiende el problema
   */
  public int getIdActivista() {
    return idActivista;
  }

  /**
   * Método setIdActivista
   *
   * @param idActivista Recibe el ID del activista que atenderá el problema
   */
  public void setIdActivista(int idActivista) {
    this.idActivista = idActivista;
  }

  /**
   * Método toString()
   *
   * @return String con todos los atributos de la clase ProblemaActivista
   */
  @Override
  public String toString() {
    return "ProblemaActivista{" + "idProblema=" + idProblema + ", idActivista=" + idActivista + '}';
  }
}
