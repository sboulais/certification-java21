void main() {

}

// Règle de la covariance :
// Même nom, même liste de paramètres, et type de retour
// identique ou plus spécifique.

class A {
    static Number add(int a, int b) {
        return a + b;
    }
}

class B extends A {
    static Integer add(int a, int b) {
        return a + b; // Type de retour covariant.
    }
}