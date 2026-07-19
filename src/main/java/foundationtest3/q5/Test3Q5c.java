package foundationtest3.q5;

// Le mot-clé final :
// - Appliqué à une classe, signifie que celle-ci ne peut pas être sous-classée.
// - Appliqué à une méthode, signifie que celle-ci ne peut pas être redéfinie (elle peut toutefois être surchargée).
// - Appliqué à une variable, signifie que celle-ci est une constante.

final class ClassA extends ClassC  {

}

final class ClassB extends ClassC {

}

sealed class ClassC permits ClassA, ClassB {

}




