/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.academiaguardianes;

import com.mycompany.academiaguardianes.view.MainFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author tamar
 */
public class AcademiaGuardianes {

        public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}
