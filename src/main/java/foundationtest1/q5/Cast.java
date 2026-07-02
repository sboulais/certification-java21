void main() {

    IO.println("Byte : " + Byte.BYTES);
    IO.println("Short : " + Short.BYTES);
    IO.println("Integer : " + Integer.BYTES);
    IO.println("Long : " + Long.BYTES);
    IO.println("Float : " + Float.BYTES);
    IO.println("Double : " + Double.BYTES);
    IO.println("Char : " + Character.BYTES);

    byte byteVar        = 54;           // (1 byte)
    char charVar        = 'a';          // (2 bytes)
    short shortVar      = 10;           // (2 bytes)
    int intVar          = 45;           // (4 bytes)
    float floatVar      = 1.2345f;      // (4 bytes)
    long longVar        = 6789L;        // (8 bytes)
    double doubleVar    = 1.23456789;   // (8 bytes)

    longVar     = charVar;          // char to long
    shortVar    = byteVar;          // byte to short

    // Les types short et char font tous les deux 2 bytes
    // mais l'un est signé, l'autre non. Donc il faut un cast :

    charVar     = (char) shortVar;  // short to char (need explicit cast)
    shortVar    = (short) charVar;  // char to short (need explicit cast)

    floatVar    = intVar;           // float to int
    intVar      = (int) floatVar;   // int to float (need explicit cast)

    // Est-ce que toutes les valeurs possibles du type source rentrent
    // forcément dans la plage du type cible, en tolérant une éventuelle perte
    // de précision (mais pas un dépassement de capacité) ?
}