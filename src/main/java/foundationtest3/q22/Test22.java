package foundationtest3.q22;

class Test22 {

    // Un champ d'instance final d'une classe doit être initialisé lors de
    // l'initialisation de l'instance. Cela signifie qu'il doit être initialisé
    // soit dans un initialiseur d'instance, soit dans chaque constructeur.

    final int a;

    Test22() {
        this.a = 5;
    }

    Test22(int i) {
        this.a = i;
    }
}
