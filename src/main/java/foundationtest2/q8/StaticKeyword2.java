package foundationtest2.q8;

// Sur une classe située au niveau du package,
// static n'est pas autorisé
class StaticKeyword2 {

    void main() {

    }

    // Mais il est autorisé sur une sous classe
    static class staticNested {

    }

    class nonStaticNested {

    }

    // Sur une classe anonyme, static n'est pas autorisé
    Object maClasseAnonyme = new Facture() {
        public void valider() {
            IO.println("Facture validée");
        }
    };

    void exporter() {
        // Sur une classe locale, static n'est pas autorisé
        class filtrerParDate {
            void exporter() {
                IO.println("Factures exportées par date");
            }
        }
    }
}

interface Facture {
    void valider();
}
