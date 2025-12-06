/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.view.arma;

import com.mycompany.academiaguardianes.controller.ArmaController;
import com.mycompany.academiaguardianes.model.Arma;


import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 *
 * @author tamar
 */

public class PanelArma extends JPanel {

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPrecision;
    private JTable tabla;

    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private ArmaController controller;

    private final Color rosaFondo = new Color(255, 245, 250);   
    private final Color rosaPanel = new Color(255, 238, 245);   
    private final Color rosaBorde = new Color(255, 205, 220);   
    private final Color textoGris = new Color(70, 70, 70);

    public PanelArma(ArmaController controller) {
        this.controller = controller;
        initComponents();
        cargarTabla();
    }

    private void initComponents() {

        setLayout(new GridLayout(1, 2, 15, 0));
        setBackground(rosaFondo);

        // -------------------------
        // PANEL IZQUIERDO: FORMULARIO
        // -------------------------
        JPanel panelDatos = new JPanel();
        panelDatos.setBackground(rosaPanel);
        panelDatos.setBorder(new TitledBorder(
                new LineBorder(rosaBorde, 2, true),
                "Datos de armas",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                textoGris
        ));
        panelDatos.setLayout(null);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(20, 25, 120, 25);
        lblId.setForeground(textoGris);

        txtId = new JTextField();
        txtId.setBounds(20, 50, 80, 25);
        txtId.setEditable(false);
        txtId.setBackground(new Color(245, 245, 245));

        JLabel lblNombre = new JLabel("NOMBRE ARMA");
        lblNombre.setBounds(20, 85, 150, 25);
        lblNombre.setForeground(textoGris);

        txtNombre = new JTextField();
        txtNombre.setBounds(20, 110, 200, 25);

        JLabel lblPrecision = new JLabel("PRECISIÓN (0 - 1)");
        lblPrecision.setBounds(20, 145, 150, 25);
        lblPrecision.setForeground(textoGris);

        txtPrecision = new JTextField("0");
        txtPrecision.setBounds(20, 170, 100, 25);

        btnAgregar = new JButton("Agregar arma");
        btnAgregar.setBounds(20, 215, 110, 32);
        btnAgregar.setBackground(rosaBorde);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(140, 215, 110, 32);
        btnActualizar.setBackground(rosaBorde);

        btnEliminar = new JButton("Eliminar arma");
        btnEliminar.setBounds(260, 215, 110, 32);
        btnEliminar.setBackground(rosaBorde);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(380, 215, 110, 32);
        btnLimpiar.setBackground(rosaBorde);

        panelDatos.add(lblId);
        panelDatos.add(txtId);
        panelDatos.add(lblNombre);
        panelDatos.add(txtNombre);
        panelDatos.add(lblPrecision);
        panelDatos.add(txtPrecision);
        panelDatos.add(btnAgregar);
        panelDatos.add(btnActualizar);
        panelDatos.add(btnEliminar);
        panelDatos.add(btnLimpiar);

        // -------------------------
        // PANEL DERECHO: TABLA
        // -------------------------
        JPanel panelLista = new JPanel();
        panelLista.setBackground(rosaPanel);
        panelLista.setBorder(new TitledBorder(
                new LineBorder(rosaBorde, 2, true),
                "Armas disponibles",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                textoGris
        ));
        panelLista.setLayout(new BorderLayout());

        tabla = new JTable();
        
        tabla = new JTable();
        tabla.setBackground(new Color(255, 242, 247));        // Rosa pastel muy suave
        tabla.setForeground(new Color(80, 80, 80));           // Texto gris
        tabla.setSelectionBackground(new Color(255, 210, 225)); // Selección rosa pastel
        tabla.setSelectionForeground(Color.BLACK);

        tabla.setGridColor(new Color(255, 210, 225));          // Líneas pastel
        tabla.setRowHeight(25);

        tabla.getTableHeader().setBackground(new Color(255, 220, 235)); // rosa pastel cabecera
        tabla.getTableHeader().setForeground(new Color(60, 60, 60));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        tabla.getTableHeader().setBorder(new LineBorder(new Color(255, 205, 220), 1));


        JScrollPane scroll = new JScrollPane(tabla);

        panelLista.add(scroll, BorderLayout.CENTER);

        // Añadir paneles al principal
        add(panelDatos);
        add(panelLista);

        // -------------------------
        // EVENTOS
        // -------------------------
        btnAgregar.addActionListener(e -> guardarArma());
        btnActualizar.addActionListener(e -> actualizarArma());
        btnEliminar.addActionListener(e -> eliminarArma());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarSeleccion();
            }
        });
    }

    // ---------------------------
    // ACCIONES CRUD
    // ---------------------------

    private void guardarArma() {
        try {
            String nombre = txtNombre.getText().trim();
            String precisionTxt = txtPrecision.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.");
                return;
            }

            double precision = Double.parseDouble(precisionTxt);

            if (precision < 0 || precision > 1) {
                JOptionPane.showMessageDialog(this, "La precisión debe ser entre 0 y 1.");
                return;
            }

            Arma arma = new Arma();
            arma.setNombre(nombre);
            arma.setPrecision(precision);

            controller.crear(arma);
            JOptionPane.showMessageDialog(this, "Arma registrada correctamente.");

            cargarTabla();
            limpiarFormulario();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La precisión debe ser un número decimal.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }

    private void actualizarArma() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un registro.");
                return;
            }

            int id = Integer.parseInt(txtId.getText());
            String nombre = txtNombre.getText().trim();
            double precision = Double.parseDouble(txtPrecision.getText());

            if (precision < 0 || precision > 1) {
                JOptionPane.showMessageDialog(this, "La precisión debe estar entre 0 y 1.");
                return;
            }

            Arma arma = new Arma(id, nombre, precision);

            controller.actualizar(arma);
            JOptionPane.showMessageDialog(this, "Arma actualizada.");

            cargarTabla();
            limpiarFormulario();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al actualizar: " + ex.getMessage());
        }
    }

    private void eliminarArma() {
        try {
            if (txtId.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un registro.");
                return;
            }

            int id = Integer.parseInt(txtId.getText());

            int resp = JOptionPane.showConfirmDialog(this,
                    "¿Eliminar el arma seleccionada?",
                    "Confirmación",
                    JOptionPane.YES_NO_OPTION);

            if (resp == JOptionPane.YES_OPTION) {
                controller.eliminar(id);
                JOptionPane.showMessageDialog(this, "Arma eliminada.");
                cargarTabla();
                limpiarFormulario();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al eliminar: " + ex.getMessage());
        }
    }

    // ---------------------------
    // TABLA & FORMULARIO
    // ---------------------------

    private void cargarTabla() {
        try {
            List<Arma> armas = controller.listar();

            DefaultTableModel modelo = new DefaultTableModel(
                    new Object[]{"ID", "NOMBRE", "PRECISIÓN"}, 0
            );

            for (Arma a : armas) {
                modelo.addRow(new Object[]{
                        a.getId(),
                        a.getNombre(),
                        a.getPrecision()
                });
            }

            tabla.setModel(modelo);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar tabla: " + e.getMessage());
        }
    }

    private void cargarSeleccion() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            txtId.setText(tabla.getValueAt(fila, 0).toString());
            txtNombre.setText(tabla.getValueAt(fila, 1).toString());
            txtPrecision.setText(tabla.getValueAt(fila, 2).toString());
        }
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtNombre.setText("");
        txtPrecision.setText("0");
        tabla.clearSelection();
    }
}

