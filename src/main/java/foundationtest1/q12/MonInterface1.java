package foundationtest1.q12;

interface MonInterface1 {

    //  Les méthodes par défaut introduisent
    //  une forme d'héritage multiple d'implémentation.

    default void m1() {
        IO.println("Une première implémentation de m1");
    }
}
