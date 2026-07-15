package foundationtest2.q50;

class TestClass {

    void main() {
        TestClass.getSomeClass().m1();
    }

    static SomeClass getSomeClass() {   // une méthode static
        return new SomeClass() {        // déclaration de la classe anonyme
            void m1() {
                IO.println("Hello");
            }
        };
    }
}

abstract class SomeClass {
    abstract void m1();
}