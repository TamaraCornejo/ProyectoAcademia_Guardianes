/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.view;

import com.mycompany.academiaguardianes.controller.ArmaController;
import com.mycompany.academiaguardianes.dao.mysql.MySQLArmaDAO;
import com.mycompany.academiaguardianes.view.arma.PanelArma;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author tamar
 */
public class MainFrame extends JFrame
{
    public MainFrame() {
        setTitle("ACADEMIA DE GUARDIANES DEL REINO - GESTIÓN DE ARMAS");
        setSize(1100, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {

        MySQLArmaDAO armaDAO = new MySQLArmaDAO();
        ArmaController controller = new ArmaController(armaDAO);

        PanelArma panelArma = new PanelArma(controller);
        add(panelArma, BorderLayout.CENTER);
    }

}

