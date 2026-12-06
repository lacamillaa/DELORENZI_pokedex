package org.example;

import java.sql.SQLException;
import java.util.Optional;

import static java.lang.IO.println;

public class PokeCache {
    private static PokeDB dbInstance;
    private static PokeCache instance;

    private PokeCache() {
        try {
            if (dbInstance == null) {
                dbInstance = PokeDB.getInstance();
            }
        } catch (SQLException e) {
            println("Errore nella connessione al database. Caching disabilitato");
        }
    }

    public static PokeCache getInstance() {
        if (instance == null) {
            instance = new PokeCache();
        }
        return instance;
    }

    public static Optional<Pokemon> getPokemonByID(Integer ID) {
        Optional<Pokemon> pokemonOptional = dbInstance.getCachedPokemon(ID);
        if (pokemonOptional.isEmpty()) {
            try {
                Pokemon p = API.getPokemonById(ID);
                return Optional.of(p);
            } catch (RuntimeException e) {
                println("Errore nella query all'API: " + e.getMessage());
                return Optional.empty();
            }
        }
        return pokemonOptional;
    }
}
