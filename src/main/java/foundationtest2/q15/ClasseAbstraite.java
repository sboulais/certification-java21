void main() {

    Vehicule[] vehicules = {new Bus(), new Voiture(), new Voiture()};

    for (var vehicule : vehicules) {
        // La variable vehicule va prendre plusieurs
        // formes, ici un bus ou une voiture.
        vehicule.start();
        vehicule.accelerate();
    }
    IO.println("Nombre de véhicule : " + vehicules[0].getNumberOfVehicule());
    IO.println("Nombre de véhicule : " + vehicules[1].getNumberOfVehicule());
    IO.println("Nombre de véhicule : " + vehicules[2].getNumberOfVehicule());
}

// La classe Vehicule est ici une classe abstraite
// qui ne peut pas être instanciée.

abstract class Vehicule {

    // Une classe abtraite peut avoir des membres de classe
    // ou d'instance :
    boolean started;
    static int numberOfVehicule;

    Vehicule(boolean started) {
        this.started = started;
        numberOfVehicule++;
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

    abstract void accelerate();

    int getNumberOfVehicule() {
        return numberOfVehicule;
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

    @Override
    void accelerate() {
        IO.println("Le bus accélère");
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

    @Override
    void accelerate() {
        IO.println("La voiture accélère");
    }
}

interface MonInterface {
    public static final int test = 0;
}