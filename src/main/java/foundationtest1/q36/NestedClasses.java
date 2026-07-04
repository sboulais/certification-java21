/**
 * Les classes imbriquées se divisent en deux catégories
 * non statiques et statiques :
 * - Les classes imbriquées non statiques sont appelées classes internes.
 * - Les classes imbriquées déclarées statiques sont appelées classes imbriquées statiques.
 */

void main() {
    /**
     * Pour instancier une classe interne, il faut d'abord instancier la classe externe.
     * Ensuite, créez l'objet interne à l'intérieur de l'objet externe.
     */
    OuterClass outer = new OuterClass();
    OuterClass.InnerClass inner = outer.new InnerClass();
    inner.printLastName();
    inner.printFirstName();
    inner.printAge();

    /**
     * Pour accéder à une classe imbriquée statique, il n'est pas nécessaire d'instancier la classe externe.
     * Il suffit d'utiliser le nom de la classe externe suivi du nom de la classe imbriquée statique pour
     * créer une instance de la classe imbriquée statique.
     */
    OuterClass.StaticInnerClass innerStatic = new OuterClass.StaticInnerClass();
    innerStatic.printMessage(outer);

    /**
     * Pour accéder à une classe de niveau supérieur (Top-Level Class), il suffit de créer
     * une instance de cette classe. Les classes de niveau supérieur sont des classes qui ne
     * sont pas imbriquées dans une autre classe. Elles sont définies au niveau du package et
     * peuvent être utilisées par d'autres classes du même package ou d'autres packages
     * si elles sont déclarées publiques.
     */
    TopLevelClass topLevel = new TopLevelClass();
    topLevel.printLastName(outer);
    topLevel.printFirstName(outer);
    topLevel.printAge();

    /**
     * Pour accéder à une classe imbriquée anonyme, il suffit d'appeler la méthode de l'interface
     * implémentée par la classe anonyme.
     */
    outer.frenchGreetings.greet();
    outer.spanishGreetings.greet();
}

class OuterClass {

    private String lastname;
    private String firstname;
    static private Integer age;

    OuterClass() {
        lastname = "BOULAIS";
        firstname = "Sébastien";
        age = 48;
    }

    // Une classe interne
    class InnerClass {
        // Une classe interne non statique peut avoir des membres statiques.
        static String weight;

        void printLastName() {
            IO.println(lastname + " from InnerClass");
        }

        void printFirstName() {
            IO.println(firstname + " from InnerClass");
        }

        void printAge() {
            IO.println(age + " ans from InnerClass");
        }
    }

    // Une classe interne privée
    private class PrivateInnerClass {
        private String BankAccountNumber = "1234-1234-4567-8521";
        private void printBankAccountNumber() {
            IO.println(BankAccountNumber);
        }
    }

    // Une classe imbriquée statique
    static class StaticInnerClass {
        Integer numberOfEyes = 2;
        void printMessage(OuterClass outer) {
            // IO.println(lastname);
            IO.println(outer.lastname + " from StaticInnerClass");
            IO.println(outer.firstname + " from StaticInnerClass");
            IO.println(outer.age + " ans from StaticInnerClass");
            IO.println(numberOfEyes + " yeux from StaticInnerClass");
        }
    }

    // Une classe imbriquée anonyme
    Greetings frenchGreetings = new Greetings() {
        public void greet() {
            IO.println("Bonjour " + firstname + " from AnonymousInnerClass");
        }
    };

    // Implémentation via une lambda
    Greetings spanishGreetings = () -> IO.println("Hola " + firstname + " from Lambda");
}

/**
 * Une classe de niveau supérieur est une classe qui n'est pas imbriquée
 * dans une autre classe.
 */
class TopLevelClass {

    void printLastName(OuterClass outerClass) {
        IO.println(outerClass.lastname + " from TopLevelClass");
    }

    void printFirstName(OuterClass outerClass) {
        IO.println(outerClass.firstname + " from TopLevelClass");
    }

    void printAge() {
        IO.println(OuterClass.age + " ans from TopLevelClass");
    }
}

/**
 * Une interface fonctionnelle avec 1 méthode pour saluer
 * le visiteur dans plusieurs langues.
 */
@FunctionalInterface
interface Greetings {
    void greet();
}
