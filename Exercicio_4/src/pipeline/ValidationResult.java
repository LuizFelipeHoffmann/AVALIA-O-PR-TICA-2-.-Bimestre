package pipeline;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ValidationResult {
    private final boolean success;
    private final String message;
    private final boolean modified;
    private final Set<Class<?>> skipNext;

    private ValidationResult(boolean success, String message, boolean modified, Set<Class<?>> skipNext) {
        this.success = success;
        this.message = message;
        this.modified = modified;
        this.skipNext = skipNext == null ? Collections.emptySet() : Collections.unmodifiableSet(skipNext);
    }

    public static ValidationResult ok(String msg) { return new ValidationResult(true, msg, false, null); }
    public static ValidationResult okModified(String msg) { return new ValidationResult(true, msg, true, null); }
    public static ValidationResult fail(String msg) { return new ValidationResult(false, msg, false, null); }

    public static Builder builder(boolean success) { return new Builder(success); }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public boolean isModified() { return modified; }
    public Set<Class<?>> getSkipNext() { return skipNext; }

    public static class Builder {
        private boolean success;
        private String message = "";
        private boolean modified = false;
        private Set<Class<?>> skip = new HashSet<>();
        public Builder(boolean success) { this.success = success; }
        public Builder message(String m) { this.message = m; return this; }
        public Builder modified(boolean m) { this.modified = m; return this; }
        public Builder skip(Class<?> c) { this.skip.add(c); return this; }
        public ValidationResult build() { return new ValidationResult(success, message, modified, skip); }
    }
}
