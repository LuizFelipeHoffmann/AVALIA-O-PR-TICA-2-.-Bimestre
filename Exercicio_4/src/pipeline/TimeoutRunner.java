package pipeline;

import java.util.concurrent.*;

public final class TimeoutRunner {
    private TimeoutRunner() {}

    public static <T> T runWithTimeout(Callable<T> task, long timeoutMs) throws Exception {
        ExecutorService ex = Executors.newSingleThreadExecutor();
        Future<T> f = ex.submit(task);
        try {
            return f.get(timeoutMs, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            f.cancel(true);
            throw new RuntimeException("timeout after " + timeoutMs + " ms");
        } finally {
            ex.shutdownNow();
        }
    }
}
