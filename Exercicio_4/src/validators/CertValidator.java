package validators;

import model.NFe;
import pipeline.ValidationContext;
import pipeline.ValidationResult;
import pipeline.Validator;

import java.time.Instant;

public class CertValidator implements Validator {
    public String name() { return "CertValidator"; }
    public long timeoutMs() { return 1200; }
    public ValidationResult validate(NFe doc, ValidationContext ctx) {
        if (doc.certRevogado) {
            return new ValidationResult.Builder(false).message("cert revogado").skip(DatabaseDupValidator.class).build();
        }
        if (doc.certExpirado || doc.certValidoAte.isBefore(Instant.now())) {
            return ValidationResult.fail("cert expirado");
        }
        return ValidationResult.ok("cert ok");
    }
}
