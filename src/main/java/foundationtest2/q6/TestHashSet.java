void main() {
    Set<Integer> test = new HashSet();

    test.add(12);
    test.add(25);
    test.add(30);
    test.add(25);
    test.add(7);

    // Les doublons ne sont pas acceptés.
    test.forEach(System.out::println);
}