/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 * @author Afgord
 */
public class Activista {

  // Definimos los atributos de nuestra clase Activista.
  private int idActivista;
  private String nombre;
  private String telefono;
  private Date fchIngreso;

  // Constructor vacío
  public Activista() {}

  // Constructor con todos los atributos de la clase Activista
  public Activista(int idActivista, String nombre, String telefono, Date fchIngreso) {
    this.idActivista = idActivista;
    this.nombre = nombre;
    this.telefono = telefono;
    this.fchIngreso = fchIngreso;
  }

  /**
   * Método getIdActivista()
   *
   * @return Regresa el ID del activista
   */
  public int getIdActivista() {
    return idActivista;
  }

  /**
   * Método setIdActivista()
   *
   * @param idActivista recibe el ID del activista
   */
  public void setIdActivista(int idActivista) {
    this.idActivista = idActivista;
  }

  /**
   * Método getNombre()
   *
   * @return Regresa el nombre del activista
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Método setNombre()
   *
   * @param nombre recibe el nombre del activista
   */
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  /**
   * Método getTelefono()
   *
   * @return Regresa el teléfono del activista
   */
  public String getTelefono() {
    return telefono;
  }

  /**
   * Método setTelefono()
   *
   * @param telefono recibe el ID del activista
   */
  public void setTelefono(String telefono) {
    this.telefono = telefono;
  }

  /**
   * Método getFchIngreso()
   *
   * @return Regresa la fecha de ingreso del activista
   */
  public Date getFchIngreso() {
    return fchIngreso;
  }

  /**
   * Método setFchIngreso()
   *
   * @param fchIngreso recibe la fecha de ingreso del activista
   */
  public void setFchIngreso(Date fchIngreso) {
    this.fchIngreso = fchIngreso;
  }

  /**
   * Método toString()
   *
   * @return Regresa un String con los atributos del activista
   */
  @Override
  public String toString() {
    return "Activista{"
        + "idActivista="
        + idActivista
        + ", nombre="
        + nombre
        + ", telefono="
        + telefono
        + ", fchIngreso="
        + fchIngreso
        + '}';
  }
}
