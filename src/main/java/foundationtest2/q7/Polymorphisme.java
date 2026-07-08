// Polymorphisme = Plusieurs formes

void main() {

    Vehicule[] vehicules = {new Bus(), new Voiture(), new Voiture()};

    for (var vehicule : vehicules) {
        // La variable vehicule va prendre plusieurs
        // formes, ici un bus ou une voiture.
        vehicule.start();
    }
}

// La classe Vehicule

class Vehicule {

    boolean started;

    Vehicule(boolean started) {
        this.started = started;
    }

    void start() {
        this.started = true;
    }

    void stop() {
        this.started = false;
    }

    boolean isStarted() {
        return this.started;
    }
}

// La classe Bus

class Bus extends Vehicule {

    Bus() {
        super(false);
    }

    // Nouveau comportement de la méthode start
    // pour un bus
    @Override
    void start() {
        super.start();
        IO.println("Le bus démarre (" + this.started + ")");
    }
}

// La classe Voiture

class Voiture extends Vehicule {

    Voiture() {
        super(false);
    }

    // Nouveau comportement de la méthode start
    // pour une voiture
    @Override
    void start() { // Nouveau comportement de la méthode start
        super.start();
        IO.println("La voiture démarre (" + this.started + ")");
    }
}