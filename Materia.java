/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectonotas;

import java.util.Date;

public class Materia {
    private int Codigo;
    private String Nombre;
    private Date Fecha;
    private Carrera carrera;

    public Materia() {
    }

    public Materia(int Codigo, String Nombre, Date Fecha, Carrera carrera) {
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.Fecha = Fecha;
        this.carrera = carrera;
    }

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public Date getFecha() {
        return Fecha;
    }

    public void setFecha(Date Fecha) {
        this.Fecha = Fecha;
    }

    public Carrera getCarrera() {
        return carrera;
    }

    public void setCarrera(Carrera carrera) {
        this.carrera = carrera;
    }
}

