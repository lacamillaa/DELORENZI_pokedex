package org.example;

import java.sql.SQLException;
import java.util.*;

import static java.lang.IO.*;

public class Main {
    static void main() {
        try {
            Optional<Pokemon> poke = PokeCache.getInstance().getPokemonByName("voltorb");
            if (poke.isEmpty()) println("Pokemon non esistente");
            else println(poke.get());
        }
        catch (RuntimeException e) {
            println(e.getMessage());
        }
    }
}
