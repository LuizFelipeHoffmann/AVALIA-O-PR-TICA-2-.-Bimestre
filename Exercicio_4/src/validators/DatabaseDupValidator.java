package validators;

import model.NFe;
import pipeline.ValidationContext;
import pipeline.ValidationResult;
import pipeline.Validator;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class DatabaseDupValidator implements Validator {
    private static final Set<String> NUMEROS = Collections.synchronizedSet(new HashSet<>());

    public String name() { return "DatabaseDupValidator"; }
    public long timeoutMs() { return 1000; }
    public boolean supportsRollback() { return true; }

    public ValidationResult validate(NFe doc, ValidationContext ctx) {
        if (NUMEROS.contains(doc.numero)) {
            return ValidationResult.fail("numero duplicado");
        }
        NUMEROS.add(doc.numero);
        doc.persistedNoBanco = true;
        return ValidationResult.okModified("inserido no banco");
    }

    public void rollback(NFe doc, ValidationContext ctx) {
        NUMEROS.remove(doc.numero);
        doc.persistedNoBanco = false;
    }
}
