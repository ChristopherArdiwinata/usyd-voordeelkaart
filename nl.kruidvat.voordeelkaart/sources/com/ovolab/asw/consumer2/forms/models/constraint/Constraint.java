package com.ovolab.asw.consumer2.forms.models.constraint;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.ConstraintValidation;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.AgeVerification;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.AssertTrue;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.BaseConstraint;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.ConstraintType;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.EqualsTo;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.Length;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.Max;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.Min;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.MinDate;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.OvoFutureDate;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.PastOrPresent;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.Pattern;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.Required;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.ValidDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Constraint.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001b¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b\f\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u000f¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "Landroid/os/Parcelable;", "", "errorMessage", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "parameters", "type", "", "deferred", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;Ljava/lang/String;Z)V", "Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "getType", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/BaseConstraint;", "isRequired", "()Z", "", "element", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "step", "", "providedForm", "Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "validateElement", "(Ljava/lang/Object;Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;)Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "getParameters", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "Z", "getDeferred", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Constraint implements Parcelable {
    public static final Parcelable.Creator<Constraint> CREATOR = new Creator();
    private final boolean deferred;
    private final String errorMessage;
    private final Parameters parameters;
    private final String type;

    /* JADX INFO: compiled from: Constraint.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Constraint> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Constraint createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Constraint(parcel.readString(), Parameters.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Constraint[] newArray(int i11) {
            return new Constraint[i11];
        }
    }

    public Constraint(String str, Parameters parameters, String type, boolean z11) {
        s.i(parameters, "parameters");
        s.i(type, "type");
        this.errorMessage = str;
        this.parameters = parameters;
        this.type = type;
        this.deferred = z11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean getDeferred() {
        return this.deferred;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Parameters getParameters() {
        return this.parameters;
    }

    public final String getType() {
        return this.type;
    }

    public final boolean isRequired() {
        return s.e(this.type, ConstraintType.REQUIRED.getType());
    }

    public final ConstraintValidation validateElement(Object element, Step step, Map<String, ? extends Object> providedForm) {
        s.i(element, "element");
        s.i(step, "step");
        s.i(providedForm, "providedForm");
        BaseConstraint type = getType();
        Boolean boolValueOf = type != null ? Boolean.valueOf(type.validateElement(element, step, providedForm)) : null;
        return (boolValueOf == null || s.e(boolValueOf, Boolean.FALSE)) ? new ConstraintValidation(this, true) : new ConstraintValidation(this, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.errorMessage);
        this.parameters.writeToParcel(dest, flags);
        dest.writeString(this.type);
        dest.writeInt(this.deferred ? 1 : 0);
    }

    public final BaseConstraint getType() {
        String str = this.type;
        if (s.e(str, ConstraintType.AGE_VERIFICATION.getType())) {
            return new AgeVerification(this.parameters);
        }
        if (s.e(str, ConstraintType.ASSERT_TRUE.getType())) {
            return new AssertTrue();
        }
        if (s.e(str, ConstraintType.EQUALS_TO.getType())) {
            return new EqualsTo(this.parameters);
        }
        if (s.e(str, ConstraintType.LENGTH.getType())) {
            return new Length(this.parameters);
        }
        if (s.e(str, ConstraintType.MAX.getType())) {
            return new Max(this.parameters);
        }
        if (s.e(str, ConstraintType.MIN.getType())) {
            return new Min(this.parameters);
        }
        if (s.e(str, ConstraintType.MIN_DATE.getType())) {
            return new MinDate(this.parameters);
        }
        if (s.e(str, ConstraintType.PAST_OR_PRESENT.getType())) {
            return new PastOrPresent();
        }
        if (s.e(str, ConstraintType.PATTERN.getType())) {
            return new Pattern(this.parameters);
        }
        if (s.e(str, ConstraintType.REQUIRED.getType())) {
            return new Required();
        }
        if (s.e(str, ConstraintType.VALID_DATE.getType())) {
            return new ValidDate();
        }
        if (s.e(str, ConstraintType.OVO_FUTURE_DATE.getType())) {
            return new OvoFutureDate(this.parameters);
        }
        return null;
    }

    public /* synthetic */ Constraint(String str, Parameters parameters, String str2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? new Parameters(null, null, null, null, null, null, null, 127, null) : parameters, str2, (i11 & 8) != 0 ? false : z11);
    }
}
