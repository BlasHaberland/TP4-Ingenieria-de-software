/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ing_software_tp4.models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Blas
 */
public class Single {

    private String DNI;
    private String nombreCompleto;
    private String direccion;
    private String localidad;
    private String email;
    private String estadoCivil;
    private int edad;
    private Character sexo;
    private boolean hijos;
    private int numeroTarjeta;
    //private Image foto;
    private Single crush;

    //relaciones
    private Profile perfilActual;
    private List<Prefer> historialPrefer;
    private List<StoryMatch> historialMatch;

    //Constructor
    public Single() {
        this.perfilActual = new Profile();
        this.historialPrefer = new ArrayList<>();
        this.historialMatch = new ArrayList<>();
    }

    //Metodos
    public void bajaCrush() {
        try {
            this.crush = null;
        } catch (Exception e) {
            System.out.println("Ocurrio un error: " + e);
        }
    }

    public void abrirVideochat() {
        System.out.println("Comenzando comunicacion por chat...");
    }

    public void registrarMatch(StoryMatch match) {
        try {
            this.historialMatch.add(match);
            System.out.println("Nuevo Match añadido. Total: " + this.historialMatch.size());
        } catch (Exception e) {
            System.out.println("Error al registrar el match");
        }
    }

    public void darBajaVoluntaria() {
        System.out.println("Se dio de baja voluntaria");
        //Se calcularia el precio de la baja segun la cantidad de citas y emparejamientos.
    }

    public boolean comunicarFeedback(Single sigle) {
        System.out.println("Calculando feedback");
        // El feedback se calcularia ponderando los gustos que tiene cada usuario respecto al perfil en el que esta interesado
        return true;
    }

    //Getters y Setters
    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Character getSexo() {
        return sexo;
    }

    public void setSexo(Character sexo) {
        this.sexo = sexo;
    }

    public boolean isHijos() {
        return hijos;
    }

    public void setHijos(boolean hijos) {
        this.hijos = hijos;
    }

    public int getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(int numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public Single getCrush() {
        return crush;
    }

    public void setCrush(Single crush) {
        this.crush = crush;
    }

    public Profile getPerfilActual() {
        return perfilActual;
    }

    public void setPerfilActual(Profile perfilActual) {
        this.perfilActual = perfilActual;
    }

    public List<Prefer> getHistorialPrefer() {
        return historialPrefer;
    }

    public void setHistorialPrefer(List<Prefer> historialPrefer) {
        this.historialPrefer = historialPrefer;
    }

    public List<StoryMatch> getHistorialMatch() {
        return historialMatch;
    }

    public void setHistorialMatch(List<StoryMatch> historialMatch) {
        this.historialMatch = historialMatch;
    }

    @Override
    public String toString() {
        return "Single {"
                + "\n  DNI: '" + DNI + '\''
                + ",\n  Nombre: '" + nombreCompleto + '\''
                + ",\n  Direccion: '" + direccion + '\''
                + ",\n  Localidad: '" + localidad + '\''
                + ",\n  Email: '" + email + '\''
                + ",\n  Estado Civil: '" + estadoCivil + '\''
                + ",\n  Edad: " + edad
                + ",\n  Sexo: " + sexo
                + ",\n  Hijos: " + hijos
                + ",\n  Tarjeta: " + numeroTarjeta
                + ",\n  Crush: " + crush.getNombreCompleto()
                + ",\n  Perfil Actual: " + perfilActual
                + "\n}";
    }

}
