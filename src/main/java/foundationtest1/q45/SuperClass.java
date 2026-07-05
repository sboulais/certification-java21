void main() {
    MaSousClass maSousClass1 = new MaSousClass();
    maSousClass1.printMethod();

    MaSousClass maSousClass2 = new MaSousClass(1.0f, 2.0f, 3.0f);
    maSousClass2.printMethod();

    MaSousClass maSousClass3 = new MaSousClass(6.0f);
    maSousClass3.printMethod();
}

/**
 * MaSuperClass
 */
public class MaSuperClass {
    Float height;
    Float width;
    Float weight;

    MaSuperClass() {
        IO.println("Constructeur par défaut de MaSuperClass");
        this.width = this.height = this.weight = 5.0f;
    }

    MaSuperClass(Float height, Float width, Float weight) {
        this.height = height;
        this.width = width;
        this.weight = weight;
    }

    public void printMethod() {
        IO.println("Printed in MaSuperClass : " + height + ", " + width + ", " + weight);
    }
}

/**
 * MaSousClass
 */
public class MaSousClass extends MaSuperClass {

    MaSousClass() {
        // Si un constructeur n'appelle pas explicitement
        // le constructeur de la superclasse,
        // le compilateur Java insère automatiquement
        // un appel au constructeur sans argument de cette dernière.
    }

    MaSousClass(Float height, Float width, Float weight) {
        super(height, width, weight);
    }

    MaSousClass(Float weight) {
        // Appelle un autre constructeur de la même classe.
        this(weight * 3, weight * 2, weight * 1);
    }

    /**
     * Si la méthode redéfinit une méthode de sa superclasse, on peut appeler la méthode redéfinie
     * à l'aide du mot-clé `super`.
     */
    public void printMethod() {
        super.printMethod();
        IO.println("Printed in MaSousClass : " + height + ", " + width + ", " + weight);
    }
}