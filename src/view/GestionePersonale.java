package view;

import java.util.Scanner;
import controller.Azienda;
import model.*;

public class GestionePersonale {
    public static void main(String[] args) {
        Azienda azienda = new Azienda();
        Scanner sc = new Scanner(System.in);
        boolean attivo = true;

        while (attivo) {
            System.out.println("\n--- GESTIONE PERSONALE ---");
            System.out.println("1. Mostra tutti i dipendenti");
            System.out.println("2. Aggiungi Sviluppatore");
            System.out.println("3. Cerca dipendente per nome");
            System.out.println("4. Rimuovi dipendente per nome");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            int scelta = Integer.parseInt(sc.nextLine());

            switch (scelta) {
                case 1 -> {
                    if (azienda.getDipendenti().isEmpty()) {
                        System.out.println("Nessun dipendente registrato.");
                    } else {
                        azienda.getDipendenti().forEach(System.out::println);
                    }
                }
                case 2 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Stipendio base: ");
                    double base = Double.parseDouble(sc.nextLine());
                    System.out.print("Linguaggi (separati da ;): ");
                    String[] lang = sc.nextLine().split(";");
                    azienda.aggiungiDipendente(new Sviluppatore(nome, base, lang));
                    System.out.println("Sviluppatore aggiunto e salvato su CSV!");
                }
                case 3 -> {
                    System.out.print("Nome da cercare: ");
                    Dipendente d = azienda.cercaDipendente(sc.nextLine());
                    System.out.println(d != null ? d : "Dipendente non trovato.");
                }
                case 4 -> {
                    System.out.print("Nome da rimuovere: ");
                    boolean ok = azienda.rimuoviDipendente(sc.nextLine());
                    System.out.println(ok ? "Dipendente rimosso." : "Dipendente non trovato.");
                }
                case 0 -> attivo = false;
                default -> System.out.println("Scelta non valida.");
            }
        }
        sc.close();
    }
}
