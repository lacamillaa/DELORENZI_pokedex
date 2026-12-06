package org.example;

import java.sql.*;
import java.util.List;
import java.util.Optional;

import static java.lang.IO.*;

public class PokeDB {
    private Connection connection;
    private static PokeDB instance;

    private PokeDB() throws SQLException {
        String url = "jdbc:sqlite:pokemon.db";
        this.connection = DriverManager.getConnection(url);
        println("Connesso con successo al database");
    }

    public static PokeDB getInstance() throws SQLException {
        if (instance == null) instance = new PokeDB();
        return instance;
    }

    public Optional<Pokemon> getCachedPokemon(int ID) {
        try {
            if (connection == null || !connection.isValid(5)) {
                println("La connessione è scaduta o invalida");
            }
        } catch (SQLException e) {
            System.err.println("La connessione è scaduta o invalida");
            return Optional.empty();
        }

        String query = "SELECT * FROM pokemon WHERE ID = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, ID);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                Integer id = rs.getInt("ID");
                String name = rs.getString("name");
                String type1 = rs.getString("type1");
                Integer nTypes = rs.getInt("ntypes");
                String type2 = null;
                if (nTypes > 1) {
                    type2 = rs.getString("type2");
                }
                Types t1 = new Types(1, new Type(type1));
                Types t2 = new Types(2, new Type(type2));
                Pokemon res = new Pokemon(id, name, nTypes == 2 ? List.of(t1, t2) : List.of(t1));
                return Optional.of(res);
            }
        } catch (SQLException e) {
            println("Si è verificato un errore con la query: " + e.getMessage());
            return Optional.empty();
        }
        return Optional.empty();
    }
}
