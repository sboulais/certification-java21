void main() {
    new MyTask().start();
    new MyTask().start();
}

class MyTask extends Thread {

    static final ReentrantLock lock = new ReentrantLock();
    static volatile int i1, i2, j1, j2, k1, k2;

    // Méthode exécutée par chaque thread lancé via start().
    public void run() {
        while(true) {
            workWithLocks();
            workWithoutLocks();
        }
    }

    void workWithLocks() {

        lock.lock(); // équivalent à un bloc synchronized
        try {
            i1++;
            i2++;
        } finally {
            lock.unlock();
        }

        lock.lock(); // équivalent à un bloc synchronized
        try {
            k1++;
            k2++;
        } finally {
            lock.unlock();
        }

        j1++;
        j2++;
    }

    void workWithoutLocks() {
        if (i1 != i2) IO.println("i");
        if (j1 != j2) IO.println("j delta : " + (j1 - j2));
        if (k1 != k2) IO.println("k");
    }
}
