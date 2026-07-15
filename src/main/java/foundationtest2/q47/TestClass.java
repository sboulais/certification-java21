void main() {
    A.add();
}

class A {
    static int i = 10;
    int j = 20;

    static void add() {
        // Depuis Java 8, on distingue les variables "effectively final", c'est à dire qu'elle
        // n'est jamais réassignée après son initialisation. Une variable automatique est un terme
        // ancien pour désigner les variables locales de la méthode.

        int k = 30; // k est ici une variable automatique "effectively final"
        // k = 40;  // Le code ne compilera pas car k ne sera plus "effectively final"

        final int m = 50;

        class B {
            B() {
                IO.println(i);      // OK : i est static
                // IO.println(j);   // Erreur de compilation : j n'est pas static
                IO.println(k);      // OK : k est "Effectively final"
                IO.println(m);      // OK : m est final
            }
        }

        new B();
    }
}

