package foundationtest3.q5;

class Test3Q5b {

    class Base {
        int i = 10;
        static int x = 30;
    }

    class Sub extends Base {
        // Le "masquage" (hiding) d'une variable, c'est simplement :
        // la sous-classe déclare sa propre variable avec le même nom que celle de la classe parente.
        // Ce n'est pas une modification de la variable du parent — c'est une nouvelle variable,
        // complètement indépendante, qui vit à côté de l'autre.
        int i = 20;
        static int x = 40;
    }

    void main() {
        Base a = new Base();
        Sub b = new Sub();
        IO.println(a.i);
        IO.println(a.x);
        IO.println(b.i);
        IO.println(b.x);
    }
}
