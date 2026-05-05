package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.Parameters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Length.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0014H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/Length;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "parameters", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;)V", "min", "", "max", "typeIdentifier", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "getTypeIdentifier", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "validateElement", "", "element", "", "step", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "providedForm", "", "", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Length implements BaseConstraint {
    private final int max;
    private final int min;
    private final ConstraintType typeIdentifier;

    public Length(Parameters parameters) {
        s.i(parameters, "parameters");
        Integer min = parameters.getMin();
        this.min = min != null ? min.intValue() : 0;
        Integer max = parameters.getMax();
        this.max = max != null ? max.intValue() : Integer.MAX_VALUE;
        this.typeIdentifier = ConstraintType.LENGTH;
    }

    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    public ConstraintType getTypeIdentifier() {
        return this.typeIdentifier;
    }

    @Override // com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint
    public boolean validateElement(Object element, Step step, Map<String, ? extends Object> providedForm) {
        s.i(element, "element");
        s.i(step, "step");
        s.i(providedForm, "providedForm");
        if (element instanceof String) {
            int i11 = this.min;
            int i12 = this.max;
            int length = ((String) element).length();
            return i11 <= length && length <= i12;
        }
        if (element instanceof Number) {
            int i13 = this.min;
            int i14 = this.max;
            int length2 = element.toString().length();
            if (i13 <= length2 && length2 <= i14) {
                return true;
            }
        }
        return false;
    }
}
