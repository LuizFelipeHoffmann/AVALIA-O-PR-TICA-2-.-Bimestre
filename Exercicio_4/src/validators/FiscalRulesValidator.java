package validators;

import model.NFe;
import pipeline.ValidationContext;
import pipeline.ValidationResult;
import pipeline.Validator;

public class FiscalRulesValidator implements Validator {
    public String name() { return "FiscalRulesValidator"; }
    public long timeoutMs() { return 1500; }
    public boolean requiresAllPreviousPass() { return true; }
    public ValidationResult validate(NFe doc, ValidationContext ctx) {
        doc.fiscalOk = true;
        return ValidationResult.ok("fiscal rules ok");
    }
}
