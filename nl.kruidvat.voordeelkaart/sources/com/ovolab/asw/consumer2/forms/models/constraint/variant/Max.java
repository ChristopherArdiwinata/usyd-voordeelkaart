package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.constraint.Parameters;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Max.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000f0\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/Max;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "parameters", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;)V", "max", "", "typeIdentifier", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "getTypeIdentifier", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "validateElement", "", "element", "", "step", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "providedForm", "", "", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Max implements BaseConstraint {
    private final int max;
    private final ConstraintType typeIdentifier;

    public Max(Parameters parameters) {
        s.i(parameters, "parameters");
        Integer max = parameters.getMax();
        this.max = max != null ? max.intValue() : 0;
        this.typeIdentifier = ConstraintType.MAX;
    }

    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    public ConstraintType getTypeIdentifier() {
        return this.typeIdentifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean validateElement(java.lang.Object r4, com.ovolab.asw.consumer2.forms.models.Step r5, java.util.Map<java.lang.String, ? extends java.lang.Object> r6) {
        /*
            r3 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.s.i(r4, r0)
            java.lang.String r0 = "step"
            kotlin.jvm.internal.s.i(r5, r0)
            java.lang.String r5 = "providedForm"
            kotlin.jvm.internal.s.i(r6, r5)
            boolean r5 = r4 instanceof java.lang.String
            r6 = 1
            r0 = 0
            if (r5 == 0) goto L26
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L38
            double r4 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.Exception -> L38
            int r1 = r3.max     // Catch: java.lang.Exception -> L38
            double r1 = (double) r1
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L23
            goto L24
        L23:
            r6 = r0
        L24:
            r0 = r6
            goto L38
        L26:
            boolean r5 = r4 instanceof java.lang.Number
            if (r5 == 0) goto L38
            java.lang.Number r4 = (java.lang.Number) r4     // Catch: java.lang.Exception -> L38
            double r4 = r4.doubleValue()     // Catch: java.lang.Exception -> L38
            int r1 = r3.max     // Catch: java.lang.Exception -> L38
            double r1 = (double) r1
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L23
            goto L24
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.forms.models.constraint.variant.Max.validateElement(java.lang.Object, com.ovolab.asw.consumer2.forms.models.Step, java.util.Map):boolean");
    }
}
