package pipeline;

import model.NFe;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidationPipeline {
    private final List<Validator> chain = new ArrayList<>();

    public ValidationPipeline add(Validator v) { chain.add(v); return this; }

    public List<ValidationResult> run(NFe doc, ValidationContext ctx) {
        List<ValidationResult> results = new ArrayList<>();
        Set<Class<?>> skipped = new HashSet<>();
        boolean allPrevPassed = true;

        for (Validator v : chain) {
            if (skipped.contains(v.getClass())) {
                ctx.log("skipped by rule: " + v.name());
                continue;
            }
            if (v.requiresAllPreviousPass() && !allPrevPassed) {
                ctx.log("skipped because previous did not pass: " + v.name());
                continue;
            }
            if (ctx.shouldBreak()) {
                ctx.log("circuit open, stopping at: " + v.name());
                break;
            }
            ValidationResult r;
            try {
                r = TimeoutRunner.runWithTimeout(() -> v.validate(doc, ctx), v.timeoutMs());
            } catch (Exception e) {
                ctx.countFailure();
                allPrevPassed = false;
                ctx.log(v.name() + " failed: " + e.getMessage());
                results.add(ValidationResult.fail(v.name() + " exception: " + e.getMessage()));
                continue;
            }
            results.add(r);
            ctx.log(v.name() + " -> " + (r.isSuccess() ? "OK" : "FAIL") + " : " + r.getMessage());
            if (!r.isSuccess()) {
                ctx.countFailure();
                allPrevPassed = false;
                skipped.addAll(r.getSkipNext());
            } else {
                if (r.isModified() && v.supportsRollback()) {
                    ctx.registerRollback(v);
                }
            }
        }

        if (ctx.failures() > 0) {
            ctx.log("failures=" + ctx.failures() + " -> running rollback if any");
            ctx.runRollback(doc);
        }
        return results;
    }
}
