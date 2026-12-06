package org.example;

import java.sql.SQLException;
import java.util.*;

import static java.lang.IO.*;

public class Main {
    static void main() {
        for (int id = 1; id <= 100; id++) {
            try {
                Optional<Pokemon> poke = PokeCache.getInstance().getPokemonByID(id);
                if (poke.isEmpty()) println("Pokemon non esistente");
                else println(poke.get());
            }
            catch (RuntimeException e) {
                println(e.getMessage());
            }
        }
    }
}
