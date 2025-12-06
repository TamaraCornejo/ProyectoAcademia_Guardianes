/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.academiaguardianes.model;

/**
 *
 * @author tamar
 */
public class Arma 
{
    private int id;
    private String nombre;
    private double precision;

    public Arma() {} //constructor vacío para luego crear objetos de manera sencilla

    public Arma(int id, String nombre, double precision) 
    {
        this.id = id;
        this.nombre = nombre;
        this.precision = precision;
    }

    public Arma(String nombre, double precision) 
    {
        this.nombre = nombre;
        this.precision = precision;
    }

    public int getId() 
    {
        return id;
    }
    
    public void setId(int id) 
    {
        this.id = id;
    }

    public String getNombre() 
    {
        return nombre;
    }

    public void setNombre(String nombre) 
    {
        this.nombre = nombre;
    }

    public double getPrecision() 
    {
        return precision;
    }

    public void setPrecision(double precision) 
    {
        this.precision = precision;
    }
    
}
