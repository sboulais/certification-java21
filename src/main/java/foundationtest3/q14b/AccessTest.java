package foundationtest3.q14b;

public class AccessTest {
    int a;
    private int b;
    protected void c() {
        // Visible depuis le code d'une sous-classe (dans un autre package),
        // et uniquement via une référence du type de cette sous-classe (ou this).
    }
    public int d() {
        // Visible partout.
        return 5;
    }
}
