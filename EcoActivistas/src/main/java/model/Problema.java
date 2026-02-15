/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 * @author Afgord
 */
public class Problema {

  // Definimos los atributos de nuestra clase Problema.
  private int idProblema;
  private Date fchIni;
  private Date fchFin;
  private String estado;
  private int idCliente;

  // Constructor vacío
  public Problema() {}

  // Constructor de la clase Problema con todos sus atributos.
  public Problema(int idProblema, Date fchIni, Date fchFin, String estado, int idCliente) {
    this.idProblema = idProblema;
    this.fchIni = fchIni;
    this.fchFin = fchFin;
    this.estado = estado;
    this.idCliente = idCliente;
  }

  /**
   * Método getIdProblema()
   *
   * @return Regresa el ID del problema
   */
  public int getIdProblema() {
    return idProblema;
  }

  /**
   * Método setIdProblema
   *
   * @param idProblema recibe el ID del problema
   */
  public void setIdProblema(int idProblema) {
    this.idProblema = idProblema;
  }

  /**
   * Método getFchIni()
   *
   * @return Regresa la fecha de inicio del problema
   */
  public Date getFchIni() {
    return fchIni;
  }

  /**
   * Método setFchIni
   *
   * @param fchIni recibe la fecha de inicio del problema
   */
  public void setFchIni(Date fchIni) {
    this.fchIni = fchIni;
  }

  /**
   * Método getFchFin()
   *
   * @return Regresa la fecha de cierre del problema
   */
  public Date getFchFin() {
    return fchFin;
  }

  /**
   * Método setFchFin
   *
   * @param fchFin recibe la fecha de cierre del problema
   */
  public void setFchFin(Date fchFin) {
    this.fchFin = fchFin;
  }

  /**
   * Método getEstado()
   *
   * @return Regresa el estado del problema.
   */
  public String getEstado() {
    return estado;
  }

  /**
   * Método setEstado
   *
   * @param estado recibe el estado del problema. Este solo puede pertenecer al dominio
   *     ['pendiente','concluida','cancelada']
   */
  public void setEstado(String estado) {
    this.estado = estado;
  }

  /**
   * Método getIdCliente()
   *
   * @return Regresa el ID del cliente al que pertenece el problema
   */
  public int getIdCliente() {
    return idCliente;
  }

  /**
   * Método setIdCliente
   *
   * @param idCliente recibe el ID del cliente al que pertenece el problema
   */
  public void setIdCliente(int idCliente) {
    this.idCliente = idCliente;
  }

  /**
   * Método toString()
   *
   * @return Regresa un String con todos los atributos del problema
   */
  @Override
  public String toString() {
    return "Problema{"
        + "idProblema="
        + idProblema
        + ", fchIni="
        + fchIni
        + ", fchFin="
        + fchFin
        + ", estado="
        + estado
        + ", idCliente="
        + idCliente
        + '}';
  }
}
