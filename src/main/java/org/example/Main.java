package org.example;

import java.sql.SQLException;
import java.util.*;

import static java.lang.IO.*;

public class Main {
    static void main() {
        try {
            Optional<Pokemon> p = PokeDB.getInstance().getCachedPokemon(1);
            if (p.isEmpty()) {
                println("Questo pokemon non è presente nella cache");
            }
            else {
                println(p.get());
            }
        } catch (SQLException e) {
            println("Errore nella connessione al database");
        }
        catch (RuntimeException e) {
            println(e.getMessage());
        }
    }
}
