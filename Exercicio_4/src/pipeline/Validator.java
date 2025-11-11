package pipeline;

import model.NFe;

public interface Validator {
    String name();
    long timeoutMs();
    ValidationResult validate(NFe doc, ValidationContext ctx) throws Exception;
    default boolean supportsRollback() { return false; }
    default void rollback(NFe doc, ValidationContext ctx) {}
    default boolean requiresAllPreviousPass() { return false; }
}
