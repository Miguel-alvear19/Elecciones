package com.example;

public class Main {
    public static void main(String[] args) {
       
        candidato candidato1 = new candidato();
            candidato1.pedirDatos();
    
            System.out.println("\nDatos del Candidato:");
            System.out.println("Nombre: " + candidato1.getNombre());
            System.out.println("Partido: " + candidato1.getPartido());
            System.out.println("Edad: " + candidato1.getEdad());
            System.out.println("Aspirante: " + candidato1.getAspirante());
            candidato1.tipoTarjeton();

            
    }

    
}