package foundationtest1.q2;

import java.util.concurrent.*;
import java.util.stream.LongStream;

class CallableExample {
    void main() throws ExecutionException, InterruptedException {
        Future<Long> result1 = null;
        ExecutorService executor = Executors.newFixedThreadPool(10);
        Callable<Long> worker = new MyCallable();

        // Lance la tâche immédiatement en arrière-plan sur un thread du pool, et renvoie tout de
        // suite un Future<Long> sans attendre que le calcul ne soit terminé.
        result1 = executor.submit(worker);

        // On peut continuer à faire autre chose pendant ce temps
        var result2 = LongStream.range(0, 20).map(i -> (i * 5) + (i * 9)).sum();
        IO.println("result2 = " + result2);

        // Bloque jusqu'à ce que le calcul de result1 soit terminé.
        var computedValue = result1.get();
        IO.println("result1 = " + computedValue);
        IO.println("result1 + result2 = " + (computedValue + result2));

        executor.shutdown();
    }
}