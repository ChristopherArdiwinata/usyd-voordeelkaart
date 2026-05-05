package com.ovolab.asw.consumer2.forms.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ConstraintValidation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J&\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0014¨\u0006#"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "constraint", "", "violated", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "component2", "()Z", "copy", "(Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;Z)Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "getConstraint", "Z", "getViolated", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ConstraintValidation implements Parcelable {
    public static final Parcelable.Creator<ConstraintValidation> CREATOR = new Creator();
    private final Constraint constraint;
    private final boolean violated;

    /* JADX INFO: compiled from: ConstraintValidation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ConstraintValidation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConstraintValidation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ConstraintValidation(parcel.readInt() == 0 ? null : Constraint.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ConstraintValidation[] newArray(int i11) {
            return new ConstraintValidation[i11];
        }
    }

    public ConstraintValidation(Constraint constraint, boolean z11) {
        this.constraint = constraint;
        this.violated = z11;
    }

    public static /* synthetic */ ConstraintValidation copy$default(ConstraintValidation constraintValidation, Constraint constraint, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            constraint = constraintValidation.constraint;
        }
        if ((i11 & 2) != 0) {
            z11 = constraintValidation.violated;
        }
        return constraintValidation.copy(constraint, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Constraint getConstraint() {
        return this.constraint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getViolated() {
        return this.violated;
    }

    public final ConstraintValidation copy(Constraint constraint, boolean violated) {
        return new ConstraintValidation(constraint, violated);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConstraintValidation)) {
            return false;
        }
        ConstraintValidation constraintValidation = (ConstraintValidation) other;
        return s.e(this.constraint, constraintValidation.constraint) && this.violated == constraintValidation.violated;
    }

    public final Constraint getConstraint() {
        return this.constraint;
    }

    public final boolean getViolated() {
        return this.violated;
    }

    public int hashCode() {
        Constraint constraint = this.constraint;
        return ((constraint == null ? 0 : constraint.hashCode()) * 31) + Boolean.hashCode(this.violated);
    }

    public String toString() {
        return "ConstraintValidation(constraint=" + this.constraint + ", violated=" + this.violated + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Constraint constraint = this.constraint;
        if (constraint == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            constraint.writeToParcel(dest, flags);
        }
        dest.writeInt(this.violated ? 1 : 0);
    }

    public /* synthetic */ ConstraintValidation(Constraint constraint, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(constraint, (i11 & 2) != 0 ? false : z11);
    }
}
