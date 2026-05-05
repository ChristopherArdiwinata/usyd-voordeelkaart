package com.ovolab.asw.consumer2.forms.models;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FormError.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000bB\u0019\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/FormError;", "", "message", "", "fieldName", "violated", "", "constraint", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "offendingValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;Ljava/lang/Object;)V", "constraintValidation", "Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "(Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getFieldName", "getViolated", "()Z", "getConstraint", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "getOffendingValue", "()Ljava/lang/Object;", "debugErrorMessage", "getDebugErrorMessage", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormError {
    private final Constraint constraint;
    private final String fieldName;
    private final String message;
    private final Object offendingValue;
    private final boolean violated;

    public FormError(String str, String fieldName, boolean z11, Constraint constraint, Object obj) {
        s.i(fieldName, "fieldName");
        this.message = str;
        this.fieldName = fieldName;
        this.violated = z11;
        this.constraint = constraint;
        this.offendingValue = obj;
    }

    public final Constraint getConstraint() {
        return this.constraint;
    }

    public final String getDebugErrorMessage() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.fieldName);
        sb2.append(": ");
        sb2.append(this.message);
        sb2.append(' ');
        if (this.offendingValue != null) {
            str = " (offending object:) " + this.offendingValue;
        } else {
            str = "";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final String getFieldName() {
        return this.fieldName;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Object getOffendingValue() {
        return this.offendingValue;
    }

    public final boolean getViolated() {
        return this.violated;
    }

    public /* synthetic */ FormError(String str, String str2, boolean z11, Constraint constraint, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? false : z11, constraint, (i11 & 16) != 0 ? null : obj);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FormError(ConstraintValidation constraintValidation, String fieldName) {
        s.i(constraintValidation, "constraintValidation");
        s.i(fieldName, "fieldName");
        Constraint constraint = constraintValidation.getConstraint();
        this(constraint != null ? constraint.getErrorMessage() : null, fieldName, constraintValidation.getViolated(), constraintValidation.getConstraint(), null, 16, null);
    }
}
