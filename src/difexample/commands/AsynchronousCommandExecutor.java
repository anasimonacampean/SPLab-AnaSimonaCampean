package difexample.commands;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class AsynchronousCommandExecutor {

    private final ExecutorService executorService = Executors.newFixedThreadPool(4);
    private final Map<String, Object> results = new ConcurrentHashMap<>();

    public String executeAsync(Command<?> command) {
        String requestId = UUID.randomUUID().toString();
        results.put(requestId, "PENDING");

        executorService.submit(() -> {
            try {
                Object result = command.execute();
                results.put(requestId, result != null ? result : "COMPLETED");
            } catch (Exception e) {
                results.put(requestId, "FAILED: " + e.getMessage());
            }
        });

        return requestId;
    }

    public Object getStatus(String requestId) {
        return results.get(requestId);
    }
}