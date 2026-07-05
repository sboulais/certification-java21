void main() {

    /**
     * LinkedHashMap maintient l'ordre d'insertion des paires clé-valeur. Elle
     * est déterministe, c'est à dire que l'ordre des éléments retournés lors de
     * l'itération est toujours le même.
     */
    Map<String, Integer> linkedHashMap = new LinkedHashMap<>();

    linkedHashMap.put("one", 1);
    linkedHashMap.put("two", 2);
    linkedHashMap.put("three", 3);
    linkedHashMap.put("four", 4);

    IO.println("Itération sur un LinkedHashMap :");
    linkedHashMap.forEach((k, v) -> IO.println(k + " = " + v));

    /**
     * TreeMap suit l'ordre des clés, pas l'ordre d'insertion. Elle est également
     * déterministe.
     */
    Map<String, Integer> treeMap = new TreeMap<>();
    treeMap.put("one", 1);
    treeMap.put("two", 2);
    treeMap.put("three", 3);
    treeMap.put("four", 4);

    IO.println("Itération sur un TreeMap :");
    treeMap.forEach((k, v) -> IO.println(k + " = " + v));
}