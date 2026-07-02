package foundationtest1.q2;

import java.util.concurrent.Callable;
import java.util.stream.LongStream;

class MyCallable implements Callable<Long> {
    @Override
    public Long call() throws Exception {
        Thread.sleep(2000);
        return LongStream.range(0, 10).map(i -> i * 5).sum();
    }
}
