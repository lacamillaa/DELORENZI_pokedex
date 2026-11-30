package org.example;

import java.util.*;

public class Main {
    static void main() {
        Type type1 = new Type("normal");
        Types t1 = new Types(1, type1);
        Type type2 = new Type("abcd");
        Types t2 = new Types(2, type2);
        Pokemon pokemon = new Pokemon(1, "bulbasaur", List.of(t1, t2));
        java.lang.IO.println(pokemon);
    }
}
