void main() {

/**
 * Un NavigableSet est un SortedSet étendu avec des méthodes de navigation
 * qui renvoient les correspondances les plus proches pour des cibles de recherche données.
 * Les méthodes lower, floor, ceiling et higher renvoient respectivement les éléments inférieurs,
 * inférieurs ou égaux, supérieurs ou égaux et supérieurs à un élément donné, et renvoient null
 * si aucun élément ne correspond. Étant donné qu'un NavigableSet est un SortedSet,
 * ses éléments restent triés.
 */

    NavigableSet<Integer> set = new TreeSet<>();

    IO.println("Les élément triés :");
    set.add(35);
    set.add(2);
    set.add(41);
    set.add(72);
    set.add(77);
    set.add(10);
    set.add(91);
    set.add(105);
    set.add(8);

    set.forEach(IO::println);

    // Bornes strictes :
    IO.println("Valeur inférieure la plus proche de 8 : " + set.lower(8));
    IO.println("Valeur supérieure la plus proche de 8 : " + set.higher(8));

    // Bornes inclusives :
    IO.println("Valeur inférieure ou égale à 8 : " + set.floor(8));
    IO.println("Valeur supérieure ou égale à 8 : " + set.ceiling(8));

    /**
     * Les méthodes `addFirst` et `addLast` causeront systèmatiquement une
     * exception `UnsupportedOperationException`. Dans un ensemble trié,
     * la position d'un élément est imposée par l'ordre de tri.
     */

    set.addFirst(101);
}