/**
 * Ce code met en évidence les problèmes de concurrence
 * entre threads pour accéder à une ressource.
 */
void main() {
    new MyTask().start();
    new MyTask().start();
}

/*
 * L'ATOMICITE : la modification d'une variable en mémoire nécessite plusieurs
 * opérations comme la lecture, le calcul et l'écriture. L'atomicité, c'est la
 * garantie qu'une opération s'exécute d'un seul bloc. Soit elle est entièrement
 * calculée, soit pas du tout. Ainsi les autres threads ne peuvent pas voir un
 * état intermédiaire.
 *
 * Point d'examen : volatile ne rend PAS i1++ atomique. Une incrémentation est
 * une lecture-modification-écriture, donc le verrou (synchronized) reste
 * nécessaire pour l'atomicité, même sur une variable volatile.
 */
public class MyTask extends Thread {
    /**
     * Les deux objets utilisés pour le verrouillage. C'est comme une clé unique :
     * pour entrer dans le bloc, un thread doit fournir la clé. S'il n'y a qu'une clé
     * et qu'un autre thread la détient, il attend.
     */
    static Object lock1 = new Object();
    static Object lock2 = new Object();

    /**
     * Le mot-clé volatile garantit la visibilité : toute lecture d'une variable
     * volatile voit la dernière écriture faite par n'importe quel thread.
     * Attention : volatile ne garantit PAS l'atomicité (voir i1++ ci-dessous).
     */
    static volatile int i1, i2, j1, j2, k1, k2; // Les ressources partagées

    // Méthode exécutée par chaque thread lancé via start().
    public void run() {
        while (true) {
            workWithLocks();     // phase d'écriture (avec verrous pour i et k)
            workWithoutLocks();  // phase de vérification (sans aucun verrou)
        }
    }

    /**
     * Thread de calcul + écriture des variables.
     */
    void workWithLocks() {
        // Un seul thread à la fois peut exécuter le code synchronisé sur lock1,
        // les autres attendent leur tour. i1 et i2 sont donc incrémentés
        // ensemble, de façon atomique, sous le verrou lock1.
        synchronized (lock1) {
            i1++;
            i2++;
        }
        // k1 et k2 sont incrémentés ensemble sous le verrou lock2. Comme lock2
        // est distinct de lock1, ce bloc peut s'exécuter en parallèle du bloc
        // synchronisé sur lock1 (verrous différents = pas de contention entre eux).
        synchronized (lock2) {
            k1++;
            k2++;
        }
        // Ici aucun verrou : les deux threads peuvent incrémenter j1 et j2 en
        // même temps. Comme j1++ n'est pas atomique, des incréments peuvent être
        // perdus et les valeurs devenir incohérentes.
        j1++;
        j2++;
    }

    /**
     * Thread de lecture des variables et affichage.
     */
    void workWithoutLocks() {
        // ATTENTION : ici la LECTURE n'est pas synchronisée. Même si i1 et i2
        // sont écrits atomiquement sous lock1, entre la lecture de i1 et celle
        // de i2 un autre thread peut exécuter le bloc synchronized(lock1) et
        // incrémenter les deux. On peut donc lire i1=5 puis i2=6 -> "i" s'affiche.
        // Le verrou protège l'atomicité de l'ÉCRITURE, pas celle de la lecture
        // combinée des deux variables. Pour ne jamais diverger, il faudrait lire
        // sous synchronized(lock1). "i" reste néanmoins beaucoup plus rare que "j".
        if (i1 != i2) IO.println("i");

        // j1 et j2 sont incrémentés sans aucun verrou : les deux threads y
        // accèdent sans attendre leur tour. Écriture ET lecture non protégées,
        // les valeurs divergent fréquemment.
        if (j1 != j2) IO.println("j delta : " + (j1 - j2));

        // Même situation que pour i : écriture atomique sous lock2, mais lecture
        // non synchronisée -> "k" peut aussi s'afficher, rarement.
        if (k1 != k2) IO.println("k");
    }
}
