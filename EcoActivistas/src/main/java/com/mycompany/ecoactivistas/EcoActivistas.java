/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ecoactivistas;

import controller.ActivistaController;
import controller.ClienteController;
import controller.ProblemaController;
import java.sql.Date;
import java.util.List;
import model.Activista;
import model.Cliente;
import model.Problema;

/**
 * @author Afgord
 */
public class EcoActivistas {

  public static void main(String[] args) {

    /** Pruebas de ejecución */

    // Pruebas con Cliente
    ClienteController clienteCtrl = new ClienteController();
    boolean agregado = clienteCtrl.agregarCliente("Paulina", "Canchino 897 sur", "6441633551");
    System.out.println("Cliente agregado: " + agregado);

    List<Cliente> clientes = clienteCtrl.listarClientes();
    clientes.forEach(System.out::println);

    if (!clientes.isEmpty()) {
      Cliente c = clientes.get(0);
      boolean actualizado =
          clienteCtrl.actualizarCliente(
              c.getIdCliente(), "Juan", "Teletubies 5643 norte interior 3 ", "3331125561");
      System.out.println("Cliente actualizado: " + actualizado);
    }

    // Pruebas con Activista
    ActivistaController activistaCtrl = new ActivistaController();
    boolean activistaAgregado =
        activistaCtrl.agregarActivista("Ana Lopez", "6442333669", Date.valueOf("2023-02-15"));
    System.out.println("Activista agregado: " + activistaAgregado);

    List<Activista> activistas = activistaCtrl.listarActivistas();
    activistas.forEach(System.out::println);

    // Pruebas con Problema

    ProblemaController problemaCtrl = new ProblemaController();
    if (!clientes.isEmpty()) {
      Cliente cliente = clientes.get(0);
      boolean problemaAgregado =
          problemaCtrl.agregarProblema(
              Date.valueOf("2026-02-15"), null, "pendiente", cliente.getIdCliente());
      System.out.println("Problema agregado: " + problemaAgregado);
    }

    List<Problema> problemas = problemaCtrl.listarProblemas();
    problemas.forEach(System.out::println);
  }
}
