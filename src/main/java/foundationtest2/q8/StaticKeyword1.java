void main() {
    Bicycle.addBicycle();
    Bicycle.addBicycle();
    IO.println(Bicycle.numberOfBicycles);
}

// Dans ce cas, bicycle n'est pas une classe top-level,
// c'est une classe membre. Donc elle peut être statique.
static class Bicycle {

    // Les membres d'objet :

    private int cadence;
    private int gear;
    private int speed;
    private int id;

    int getGear() {
        return gear;
    }

    // Les membres de classe. Ces membres sont communs à tous
    // les objets. Ils sont associés à la classe, et non à un
    // objet en particulier. Tout objet peut modifier la valeur
    // d'une variable de classe, mais il est également possible
    // de manipuler les variables de classe sans créer d'instance
    // de la classe.

    private static int numberOfBicycles = 0;

    static void addBicycle() {
        numberOfBicycles++;
    }

    static int getNumberOfBicycles() {
        return numberOfBicycles;
    }
}

