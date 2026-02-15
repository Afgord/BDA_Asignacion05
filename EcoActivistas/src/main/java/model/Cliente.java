/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * @author Afgord
 */
public class Cliente {

  // Definimos los atributos de nuestra clase Cliente.
  private int idCliente;
  private String nombre;
  private String direccion;
  private String telefonos;

  // Constructor vacío de la clase Cliente
  public Cliente() {}

  // Constructor con todos los atributos de la clase Cliente
  public Cliente(int idCliente, String nombre, String direccion, String telefonos) {
    this.idCliente = idCliente;
    this.nombre = nombre;
    this.direccion = direccion;
    this.telefonos = telefonos;
  }

  /**
   * Método getIdCliente()
   *
   * @return regresa el ID del Cliente
   */
  public int getIdCliente() {
    return idCliente;
  }

  /**
   * Método setIdCliente()
   *
   * @param idCliente recibe el ID del Cliente
   */
  public void setIdCliente(int idCliente) {
    this.idCliente = idCliente;
  }

  /**
   * Método getNombre()
   *
   * @return regresa el nombre del Cliente
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Método setNombre()
   *
   * @param nombre recibe el nombre del Cliente
   */
  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  /**
   * Método getDireccion()
   *
   * @return regresa la dirección del Cliente
   */
  public String getDireccion() {
    return direccion;
  }

  /**
   * Método setDireccion()
   *
   * @param direccion recibe la dirección del Cliente
   */
  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  /**
   * Método getITelefonos()
   *
   * @return regresa los telefonos del Cliente
   */
  public String getTelefonos() {
    return telefonos;
  }

  /**
   * Método setTelefonos()
   *
   * @param telefonos recibe los telefonos del Cliente
   */
  public void setTelefonos(String telefonos) {
    this.telefonos = telefonos;
  }

  /**
   * El buen toString para impresiones requeridas
   *
   * @return Regresa un String con los atributos del usuario
   */
  @Override
  public String toString() {
    return "Cliente{"
        + "idCliente="
        + idCliente
        + ", nombre="
        + nombre
        + ", direccion="
        + direccion
        + ", telefonos="
        + telefonos
        + '}';
  }
}
