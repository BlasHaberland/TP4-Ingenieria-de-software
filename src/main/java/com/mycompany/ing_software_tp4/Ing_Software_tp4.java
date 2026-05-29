/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.ing_software_tp4;

import com.mycompany.ing_software_tp4.models.Profile;
import com.mycompany.ing_software_tp4.models.Single;
import java.util.Set;

/**
 *
 * @author Blas
 */
public class Ing_Software_tp4 {

    public static void main(String[] args) {

        //Singles
        Single soltero1 = new Single();
        Single soltero2 = new Single();
        //Perfiles
        Profile perfilSoltero1 = new Profile();
        Profile perfilSoltero2 = new Profile();

        //Soltero1
        soltero1.setDNI("12345678");
        soltero1.setNombreCompleto("Fredy Mercuri");
        soltero1.setDireccion("Calle Queen 123");
        soltero1.setLocalidad("Londres");
        soltero1.setEmail("fredy@queen.com");
        soltero1.setEstadoCivil("Soltero");
        soltero1.setEdad(45);
        soltero1.setSexo('M');
        soltero1.setHijos(false);
        soltero1.setNumeroTarjeta(123456789);

        //Soltero2
        soltero2.setDNI("87654321");
        soltero2.setNombreCompleto("Michael Jackson");
        soltero2.setDireccion("Neverland Ranch 456");
        soltero2.setLocalidad("Gary");
        soltero2.setEmail("michael@pop.com");
        soltero2.setEstadoCivil("Soltero");
        soltero2.setEdad(50);
        soltero2.setSexo('M');
        soltero2.setHijos(true);
        soltero2.setNumeroTarjeta(987654321);

        //Perfil usuario1
        perfilSoltero1.setPelo("Negro");
        perfilSoltero1.setOjos("Marrones");
        perfilSoltero1.setNivelCultural("alto");
        perfilSoltero1.setCarinio("alto");
        perfilSoltero1.setCompanerismo("alto");
        perfilSoltero1.setAlegre("alto");
        perfilSoltero1.setSalidor("alto");
        perfilSoltero1.setAficiones("Cantar, tocar el piano y dar conciertos multitudinarios.");
        perfilSoltero1.setEstatura(1.77f);
        perfilSoltero1.setPeso(74.5f);

        //Perfil usuario2
        perfilSoltero2.setPelo("Negro");
        perfilSoltero2.setOjos("Marrones");
        perfilSoltero2.setNivelCultural("alto");
        perfilSoltero2.setCarinio("alto");
        perfilSoltero2.setCompanerismo("medio");
        perfilSoltero2.setAlegre("alto");
        perfilSoltero2.setSalidor("bajo");
        perfilSoltero2.setAficiones("Bailar, componer musica pop y cuidar animales.");
        perfilSoltero2.setEstatura(1.75f);
        perfilSoltero2.setPeso(65.0f);

        soltero1.setPerfilActual(perfilSoltero1);
        soltero2.setPerfilActual(perfilSoltero2);

        //Perfil usuario2
        if (soltero1.comunicarFeedback(soltero2)) {
            soltero1.setCrush(soltero2);
            soltero2.setCrush(soltero1);
            System.out.println("Se logro hacer match");
        } else {
            System.out.println("No se pudo hacer match con este usuario");
        }

        System.out.println("soltero 1: " + soltero1.toString());
        System.out.println("soltero 2: " + soltero2.toString());
    }
}
