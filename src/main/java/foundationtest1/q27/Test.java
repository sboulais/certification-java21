void main() {
    Function<Integer, String> tonAge = age -> "Ton age : " + age;
    var x = tonAge.apply(48);
    IO.println(x);
    IO.println(test(48));
}

String test(int age) {
    return "Ton age : " + age;
}

