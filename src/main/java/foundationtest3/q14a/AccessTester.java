package foundationtest3.q14a;

import foundationtest3.q14b.AccessTest;

// Un membre protected d'une super-classe située dans un autre package
// n'est accessible que via une référence du type de la sous-classe,
// jamais via une référence du type de la super-classe.

// public est visible partout.

// package-private et private restent hors de portée depuis un autre package.

class AccessTester extends AccessTest {
    void main() {
        AccessTest test = new AccessTest(); // Il y a un piège !
        IO.println(test.d());

        AccessTester tester = new AccessTester();
        tester.c();
        tester.d();
    }
}
