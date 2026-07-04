void main() {
    int[] monTableau1;  // On ne dimensionne jamais un tableau au niveau
    int monTableau2[];  // de la déclaration.

    monTableau1 = new int[10]; // On le dimmensionne au moment de l'initialisation.
    monTableau2 = new int[10];

    IO.println(monTableau1.length);
    IO.println(monTableau2.length);
}