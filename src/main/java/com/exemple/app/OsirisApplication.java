package com.exemple.app;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.exemple.model.Vol;
import com.exemple.service.VolService;

@SpringBootApplication(scanBasePackages = "com.exemple") // important pour détecter tous les beans
public class OsirisApplication implements CommandLineRunner {

    @Autowired
    private VolService service;

    public static void main(String[] args) {
        SpringApplication.run(OsirisApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ville de départ : ");
        String depart = scanner.nextLine();

        System.out.print("Ville d’arrivée : ");
        String arrivee = scanner.nextLine();

        Vol vol = new Vol();
        vol.setAd(depart);
        vol.setAa(arrivee);

        try {
            double resultat = service.calculerDuree(vol, 800);
            System.out.println("Durée du vol : " + resultat + " heures");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        scanner.close();
    }
}
