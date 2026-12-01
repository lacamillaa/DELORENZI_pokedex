package org.example;

import java.util.*;

import static java.lang.IO.*;

public class Main {
    static void main() {
        try {
            Pokemon p = API.getPokemonById(1);
            println(p);
        } catch (RuntimeException e) {
            println(e.getMessage());
        }
    }
}
