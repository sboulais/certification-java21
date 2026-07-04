void main() {
    boolean test = false;

    if (test = true)
        IO.println("test = true, return true");

    if (!(test = false))
        IO.println("test = false, return false");
}