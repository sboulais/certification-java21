void main() {
    Shipment shipment = new Shipment(1, "rue de la paix", "Lessive", "Coque de téléphone", "Poster");
    Payment payment = new Payment();

    IO.println("Nombre d'article : " + shipment.articles.length);
    IO.println(Shipment.quantity);
    IO.println(Payment.quantity);

    shipment.delivery();
    payment.delivery();
}

// Un record accepte 1 argument variable (varargs)
record Shipment(int id, String adresse, String... articles) implements Delivery {
    // int delay; Un record ne peut pas définir un champ d'instance ici
}

class Payment implements Delivery {
    int delay;
}

interface Delivery {
    int quantity = 5; // Un champ d'interface est toujours statique
    default void delivery() {
        IO.println("Livraison en cours...");
    }
}