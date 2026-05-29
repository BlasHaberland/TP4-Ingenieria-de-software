/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ing_software_tp4.models;

/**
 *
 * @author Blas
 */
public class Profile {

    private String pelo;
    private String ojos;
    private String nivelCultural;
    private String carinio;
    private String companerismo;
    private String alegre;
    private String salidor;
    private String aficiones;
    private float estatura;
    private float peso;
    //private Image foto;

    public String getPelo() {
        return pelo;
    }

    public void setPelo(String pelo) {
        this.pelo = pelo;
    }

    public String getOjos() {
        return ojos;
    }

    public void setOjos(String ojos) {
        this.ojos = ojos;
    }

    public String getNivelCultural() {
        return nivelCultural;
    }

    public void setNivelCultural(String nivelCultural) {
        this.nivelCultural = nivelCultural;
    }

    public String getCarinio() {
        return carinio;
    }

    public void setCarinio(String carinio) {
        this.carinio = carinio;
    }

    public String getCompanerismo() {
        return companerismo;
    }

    public void setCompanerismo(String companerismo) {
        this.companerismo = companerismo;
    }

    public String getAlegre() {
        return alegre;
    }

    public void setAlegre(String alegre) {
        this.alegre = alegre;
    }

    public String getSalidor() {
        return salidor;
    }

    public void setSalidor(String salidor) {
        this.salidor = salidor;
    }

    public String getAficiones() {
        return aficiones;
    }

    public void setAficiones(String aficiones) {
        this.aficiones = aficiones;
    }

    public float getEstatura() {
        return estatura;
    }

    public void setEstatura(float estatura) {
        this.estatura = estatura;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "Perfil Publico {"
                + "\n  Pelo: '" + pelo + '\''
                + ",\n  Ojos: '" + ojos + '\''
                + ",\n  Nivel Cultural: '" + nivelCultural + '\''
                + ",\n  Carino: '" + carinio + '\''
                + ",\n  Companerismo: '" + companerismo + '\''
                + ",\n  Alegre: '" + alegre + '\''
                + ",\n  Salidor: '" + salidor + '\''
                + ",\n  Aficiones: '" + aficiones + '\''
                + ",\n  Estatura: " + estatura + " m"
                + ",\n  Peso: " + peso + " kg"
                + "\n}";
    }
}
