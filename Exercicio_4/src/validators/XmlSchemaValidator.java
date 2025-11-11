package validators;

import model.NFe;
import pipeline.ValidationContext;
import pipeline.ValidationResult;
import pipeline.Validator;

public class XmlSchemaValidator implements Validator {
    public String name() { return "XmlSchemaValidator"; }
    public long timeoutMs() { return 1500; }
    public ValidationResult validate(NFe doc, ValidationContext ctx) {
        if (doc.xml == null || !doc.xml.contains("<NFe>") || !doc.xml.contains("</NFe>")) {
            return ValidationResult.fail("xml invalid");
        }
        return ValidationResult.ok("xml ok");
    }
}
