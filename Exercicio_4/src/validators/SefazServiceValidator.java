package validators;

import model.NFe;
import pipeline.ValidationContext;
import pipeline.ValidationResult;
import pipeline.Validator;

public class SefazServiceValidator implements Validator {
    public String name() { return "SefazServiceValidator"; }
    public long timeoutMs() { return 2000; }
    public boolean requiresAllPreviousPass() { return true; }

    public ValidationResult validate(NFe doc, ValidationContext ctx) {
        if (!doc.simulateSefazOk) {
            return ValidationResult.fail("sefaz returned error");
        }
        return ValidationResult.ok("sefaz ok");
    }
}
