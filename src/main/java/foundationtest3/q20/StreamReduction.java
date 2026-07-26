void main() {

    // Une opération de réduction prend une séquence d'éléments d'entrée
    // et les combine en un seul résultat récapitulatif par l'application
    // répétée d'une opération de combinaison, comme le calcul de la somme ou
    // du maximum d'un ensemble de nombres, ou l'accumulation d'éléments
    // dans une liste.
    //
    // Les classes de flux proposent plusieurs formes d'opérations de réduction
    // générales, appelées reduce() et collect(), ainsi que plusieurs formes
    // de réduction spécialisées telles que sum(), max() ou count().

    List<Integer> nombres = List.of(1,2,3,4,5,6,7,8,9,10);

    // 0 = valeur de départ
    // a est le résultat partiel
    // b est la valeur courrante
    int sommes = nombres.stream().reduce(0, (x, y) -> x + y);

    IO.println(sommes);
}