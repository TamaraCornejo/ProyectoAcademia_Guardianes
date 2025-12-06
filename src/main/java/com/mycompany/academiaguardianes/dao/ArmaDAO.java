/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.academiaguardianes.dao;

import com.mycompany.academiaguardianes.model.Arma;
import java.util.List;

/**
 *
 * @author tamar
 */
public interface ArmaDAO   //CRUD COMPLETO
{
    void crear(Arma arma) throws Exception;
    void actualizar(Arma arma) throws Exception;
    void eliminar(int id) throws Exception;
    List<Arma> listar() throws Exception;
}

  
