package org.example;

import java.sql.SQLException;
import java.util.Optional;

import static java.lang.IO.print;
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

    public Optional<Pokemon> getPokemonByName(String name) {
        Optional<Pokemon> pokemonOptional = dbInstance.getCachedPokemon(name);
        if (pokemonOptional.isEmpty()) {
            try {
                Pokemon p = API.getPokemonByName(name);
                if (dbInstance.savePokemonInDB(p)) {
                    println("Pokemon salvato nella cache");
                }
                return Optional.of(p);
            } catch (RuntimeException e) {
                println("Errore nella query all'API: " + e.getMessage());
                return Optional.empty();
            }
        } else {
            println("Restituito pokemon " + name + " dalla cache");
            return pokemonOptional;
        }
    }

    public Optional<Pokemon> getPokemonByID(Integer ID) {
        Optional<Pokemon> pokemonOptional = dbInstance.getCachedPokemon(ID);
        if (pokemonOptional.isEmpty()) {
            try {
                Pokemon p = API.getPokemonById(ID);
                if (dbInstance.savePokemonInDB(p)) {
                    println("Pokemon salvato nella cache");
                }
                return Optional.of(p);
            } catch (RuntimeException e) {
                println("Errore nella query all'API: " + e.getMessage());
                return Optional.empty();
            }
        } else {
            println("Restituito pokemon con ID " + ID + " dalla cache");
            return pokemonOptional;
        }
    }
}
