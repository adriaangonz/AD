/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.taller;

import com.taller.dao.ClienteDAO;
import com.taller.modelo.Cliente;
import com.taller.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import javax.swing.text.html.HTML;

/**
 *
 * @author adrian
 */
public class Enunciado1 {
    public static void main(String[] args) {
        JPAUtil.getEntityManager().close();
        ClienteDAO dao = new ClienteDAO();
        try {
            if (dao.buscarPorDni("33333333P") == null) {
                dao.insertar(new Cliente("33333333P", "Pedro Sanz Ruiz", null));
            }
            List<Cliente> lista = dao.listarSinTelefono();
            for (Cliente c : lista) {
                System.out.println(c.toString());
            }
            System.out.println("Clientes: " + dao.contar());
            Cliente pedro = dao.buscarPorDni("33333333P");
            if (pedro != null) {
                pedro.setTelefono("600333444");
                System.out.println("Actualizado: " + dao.actualizar(pedro));
            }
        } finally {
            JPAUtil.cerrar();
        }
    }
}
