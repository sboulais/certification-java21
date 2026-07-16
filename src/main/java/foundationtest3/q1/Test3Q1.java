void main() {
    // Classe imbriquée statique : aucune instance externe n'entre en jeu
    var nestedStatic = new OuterClass.StaticNested();
    nestedStatic.print();

    // Classe interne : doit être créée à partir d'une instance externe
    var outer = new OuterClass();

    // Pour chaque instance de la classe externe, il peut exister de nombreuses
    // instances d'une classe interne non statique.
    var inner1 = outer.new InnerClass();
    var inner2 = outer.new InnerClass();
    var inner3 = outer.new InnerClass();

    inner1.print();
    inner2.print();
    inner3.print();

    IO.println("Version : " + OuterClass.MonInterface.version);
}

static class OuterClass {

    /**
     * Une classe imbriquée statique se comporte comme une classe de
     * premier niveau qui se trouve simplement être rangée dans l'espace
     * de noms d'une autre classe.
     */
    static class StaticNested {
        // Une classe imbriquée statique peut contenir
        // des variables membres non statiques
        int quantity;
        void print() {
            IO.println("Message from static nested class");
        }
    }

    /**
     *  Une classe interne (classe imbriquée non statique) porte une
     *  référence implicite vers une instance de la classe englobante.
     */
    class InnerClass {
        // Membre statique autorisé depuis Java 16
        static String name;
        void print() {
            IO.println("Message from inner class");
        }
    }

    interface MonInterface {
        // Dans une interface, les variables membres sont forcément statiques.
        static int version = 5;
    }
}

static class Orders {
    String name;
    static int price;
    void print() {}
    static void print(int price) {}
}