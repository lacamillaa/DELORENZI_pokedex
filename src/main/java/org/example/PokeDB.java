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
                return Optional.empty();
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

    public Optional<Pokemon> getCachedPokemon(String name) {
        try {
            if (connection == null || !connection.isValid(5)) {
                println("La connessione è scaduta o invalida");
                return Optional.empty();
            }
        } catch (SQLException e) {
            println("La connessione è scaduta o invalida");
            return Optional.empty();
        }

        String query = "SELECT * FROM pokemon "
                + "INNER JOIN name_to_id on pokemon.ID = name_to_id.ID "
                + "WHERE name_to_id.name = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, name);
            ResultSet rs = statement.executeQuery();
            if (!rs.next()) return Optional.empty();
            Integer ID = rs.getInt("ID");
            String type1 = rs.getString("type1");
            Integer nTypes = rs.getInt("ntypes");
            String type2 = null;
            if (nTypes > 1) {
                type2 = rs.getString("type2");
            }
            Types t1 = new Types(1, new Type(type1));
            Types t2 = new Types(2, new Type(type2));
            Pokemon res = new Pokemon(ID, name, nTypes == 2 ? List.of(t1, t2) : List.of(t1));
            return Optional.of(res);
        } catch (SQLException e) {
            println("Errore nella query: " + e.getMessage());
            return Optional.empty();
        }
    }

    public boolean savePokemonInDB(Pokemon p) {
        try {
            if (connection == null || !connection.isValid(5)) {
                println("La connessione è scaduta o invalida");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("La connessione è scaduta o invalida");
            return false;
        }

        String query = "INSERT INTO pokemon(ID, name, type1, type2, ntypes) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, p.id());
            statement.setString(2, p.name());
            statement.setString(3, p.types().get(0).type().name());
            if (p.types().size() == 1) {
                statement.setString(4, null);
                statement.setInt(5, 1);
            } else {
                statement.setString(4, p.types().get(1).type().name());
                statement.setInt(5, 2);
            }
            statement.executeUpdate();
        } catch (SQLException e) {
            println("Errore nella query: " + e.getMessage());
            return false;
        }
        query = "INSERT INTO name_to_id(name, ID) VALUES (?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, p.name());
            statement.setInt(2, p.id());
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            println("Errore nella query: " + e.getMessage());
            return false;
        }
    }
}
