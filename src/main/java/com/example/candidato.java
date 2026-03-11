package com.example;

import java.util.Scanner;

public class candidato {
    public String nombre;
    public String partido;
    protected int edad;
    public String aspirante;

    public candidato() {
        this.nombre = "";
        this.partido = "";
        this.edad = 0;
        this.aspirante = "";
    }

    
    public String getNombre() {
        return nombre;
    }

    public String getPartido() {
        return partido;
    }

    public int getEdad() {
        return edad;
    }

    public String getAspirante() {
        return aspirante;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPartido(String partido) {
        this.partido = partido;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setAspirante(String aspirante) {
        this.aspirante = aspirante;
    }

    
    public void pedirDatos() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del candidato: ");
        setNombre(sc.nextLine());

        System.out.print("Ingrese el partido del candidato: ");
        setPartido(sc.nextLine());

        System.out.print("Ingrese la edad del candidato: ");
        setEdad(sc.nextInt());
        sc.nextLine(); 

        System.out.print("Ingrese el aspirante (senado o camara): ");
        setAspirante(sc.nextLine());
        
        sc.close();

    }

    
    public void mostrarDatos() {
        System.out.println("Nombre: " + getNombre());
        System.out.println("Partido: " + getPartido());
        System.out.println("Edad: " + getEdad());
        System.out.println("Aspirante: " + getAspirante());
    }

    public void tipoTarjeton(){
        if (aspirante.equalsIgnoreCase("senado")) {
            if (partido.equalsIgnoreCase("partido conservador colombiano")) {
                System.out.println("Tarjeton Ordinario");
            } else if (partido.equalsIgnoreCase("soberania")) {
                System.out.println("Tarjeton Indígena");
            }
        } else if (aspirante.equalsIgnoreCase("camara")) {
            if (partido.equalsIgnoreCase("cambio radical")) {
                System.out.println("Tarjeton Territorial");
            } else if (partido.equalsIgnoreCase("polo polo")) {
                System.out.println("Tarjeton Afrodescendientes");
            } else if (partido.equalsIgnoreCase("partido liberal colombiano")) {
                System.out.println("Tarjeton Indígena");
            }
        }
    }

    

}
