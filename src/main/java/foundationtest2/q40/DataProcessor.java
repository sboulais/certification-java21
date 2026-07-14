void main() {
    int[] data = { 1, 5, 9, 6 };

    // Affiche la table de 5
    IntFunction<Integer> processor = x -> x * 5;
    Arrays.stream(data).mapToObj(processor).forEach(IO::println);
}