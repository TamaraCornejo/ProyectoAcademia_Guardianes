/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.controller;

import com.mycompany.academiaguardianes.dao.ArmaDAO;
import com.mycompany.academiaguardianes.model.Arma;
import java.util.List;

/**
 *
 * @author tamar
 */
public class ArmaController {

    private ArmaDAO armaDAO;

    public ArmaController(ArmaDAO armaDAO) {
        this.armaDAO = armaDAO;
    }

    public void crear(Arma arma) throws Exception {
        armaDAO.crear(arma);
    }

    public void actualizar(Arma arma) throws Exception {
        armaDAO.actualizar(arma);
    }

    public void eliminar(int id) throws Exception {
        armaDAO.eliminar(id);
    }

    public List<Arma> listar() throws Exception {
        return armaDAO.listar();
    }
}
