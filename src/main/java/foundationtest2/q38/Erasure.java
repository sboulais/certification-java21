/**
 * Pour compiler et analyser le bytecode désassemblé :
 * $ javac Erasure.java
 * $ javap -c -p Erasure.class
 */
void main() {
    String[] mots = {"Sébastien", "Salut", "Bonjour"};
    IO.println(ErasureTestClass.withGenericType(Arrays.asList(mots)));
    IO.println(ErasureTestClass.withoutGenericType(Arrays.asList(mots)));
}

class ErasureTestClass {
    static String withGenericType(List<String> liste) {
        return liste.get(0);
    }

    static String withoutGenericType(List liste) {
        return liste.get(0).toString();
    }
}