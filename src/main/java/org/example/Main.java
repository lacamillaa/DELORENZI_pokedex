package org.example;

import java.util.Optional;

import static java.lang.IO.*;

public class Main {
    static void main() {
        try {
            while (true) {
                String searchType = readln("Vuoi ricercare per nome (N) o per ID (I)? ");
                Optional<Pokemon> resultWrapper;
                if (searchType == "I") {
                    Integer id = Integer.parseInt(readln("Inserisci l'ID del pokemon da cercare: "));
                    resultWrapper = PokeCache.getInstance().getPokemonByID(id);
                }
                else {
                    String name = readln("Inserisci il nome del pokemon da cercare: ");
                    resultWrapper = PokeCache.getInstance().getPokemonByName(name);
                }
                if (resultWrapper.isEmpty()) {
                    println("Pokemon non trovato");
                } else {
                    println("Risultato: " + resultWrapper.get());
                }
                String cont = readln("Continuare? (S/N) ");
                if (!cont.toUpperCase().equals("S")) break;
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
