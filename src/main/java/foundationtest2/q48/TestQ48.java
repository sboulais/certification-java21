void main() {
    /**
     * En réalité, le résultat affiché est -46. Cela s'explique par une
     * perte d'information lors de la conversion du type 'int' vers le type 'float',
     * les valeurs de type 'float' n'étant pas précises à neuf chiffres significatifs.
     *
     * Remarque : Il n'est pas nécessaire de connaître le nombre de chiffres significatifs
     * que peut stocker un 'float' pour l'examen. Toutefois, il est utile de comprendre la
     * perte de précision lors de l'utilisation des types 'float' et 'double'.
     */
    int a = 1234567890;
    float b = a;
    IO.println(a - (int)b);
}