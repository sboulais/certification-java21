void main() {
    DefaultConstructor obj = new DefaultConstructor(10);
}

class DefaultConstructor {

    // Le constructeur par défaut est défini par le compilateur
    // seulement si aucun autre constructeur n'est défini
    // explicitement.

    DefaultConstructor() {
        IO.println("Default constructor called");
    }

    DefaultConstructor(int a) {
        this();
        IO.println("Constructor with parameter: " + a);
    }
}
