package foundationtest1.q12;

// Java autorise l'implémentation de plusieurs interfaces.

class MaClasse implements MonInterface1, MonInterface2 {

    //  Mais si les interfaces ont des méthodes par défaut
    //  avec le même nom, il faut les redéfinir dans la classe
    //  pour lever l'ambiguïté.

    @Override
    public void m1() {
        MonInterface1.super.m1();
        MonInterface2.super.m1();
        IO.println("Mon code en plus des deux implémentations par défaut");
    }
}
