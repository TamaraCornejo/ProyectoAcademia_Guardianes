/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.dao.mysql;

import com.mycompany.academiaguardianes.dao.ArmaDAO;
import com.mycompany.academiaguardianes.db.Conexion;
import com.mycompany.academiaguardianes.model.Arma;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tamar
 */

public class MySQLArmaDAO implements ArmaDAO {

    @Override
    public void crear(Arma arma) throws Exception {
        String sql = "INSERT INTO arma(nombre, precision_disparo) VALUES (?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, arma.getNombre());
            stmt.setDouble(2, arma.getPrecision());
            stmt.executeUpdate();
        }
    }

    @Override
    public void actualizar(Arma arma) throws Exception {
        String sql = "UPDATE arma SET nombre=?, precision_disparo=? WHERE id_arma=?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, arma.getNombre());
            stmt.setDouble(2, arma.getPrecision());
            stmt.setInt(3, arma.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM arma WHERE id_arma=?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Arma> listar() throws Exception {
        String sql = "SELECT * FROM arma";
        List<Arma> lista = new ArrayList<>();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Arma a = new Arma();
                a.setId(rs.getInt("id_arma"));
                a.setNombre(rs.getString("nombre"));
                a.setPrecision(rs.getDouble("precision_disparo"));
                lista.add(a);
            }
        }
        return lista;
    }
}



