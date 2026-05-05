package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.utils.OVODate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ValidDate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ValidDate;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "<init>", "()V", "typeIdentifier", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "getTypeIdentifier", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "validateElement", "", "element", "", "step", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "providedForm", "", "", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ValidDate implements BaseConstraint {
    private final ConstraintType typeIdentifier = ConstraintType.PAST_OR_PRESENT;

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
        try {
            OVODate.INSTANCE.parseIsoDate(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
