void main() {
    float a = 5 % 5.5f;
    boolean b = true & false;
    int c = 5 + 8 * 3;
    IO.println(b);
    IO.println(c); // 5 + (8 * 3)
    IO.println(Integer.toBinaryString(7));
    IO.println(Integer.toBinaryString(~7));
    IO.println(printMe(8));
    IO.println(printMe(71));
    IO.println(printMe(22));
    IO.println(printMe(13));
}

int printMe(int x) {
    return x ^ ~x;
}