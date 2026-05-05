package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.Parameters;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: EqualsTo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/EqualsTo;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "parameters", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;)V", "fieldCompare", "", "typeIdentifier", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "getTypeIdentifier", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "validateElement", "", "element", "", "step", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "providedForm", "", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EqualsTo implements BaseConstraint {
    private final String fieldCompare;
    private final ConstraintType typeIdentifier;

    public EqualsTo(Parameters parameters) {
        s.i(parameters, "parameters");
        String fieldCompare = parameters.getFieldCompare();
        this.fieldCompare = fieldCompare == null ? "" : fieldCompare;
        this.typeIdentifier = ConstraintType.EQUALS_TO;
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
        String str = element instanceof String ? (String) element : null;
        if (str == null) {
            return false;
        }
        Field fieldByName$default = Step.getFieldByName$default(step, this.fieldCompare, null, 2, null);
        Object obj = providedForm.get(fieldByName$default != null ? fieldByName$default.getName() : null);
        if (obj != null) {
            return s.e((String) obj, str);
        }
        return false;
    }
}
