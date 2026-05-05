package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ConstraintType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006\u001f"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ConstraintType;", "Landroid/os/Parcelable;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "AGE_VERIFICATION", "ASSERT_TRUE", "EQUALS_TO", "LENGTH", "MAX", "MIN", "MIN_DATE", "PAST_OR_PRESENT", "PATTERN", "REQUIRED", "VALID_DATE", "OVO_FUTURE_DATE", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ConstraintType implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ConstraintType[] $VALUES;
    public static final Parcelable.Creator<ConstraintType> CREATOR;
    private final String type;
    public static final ConstraintType AGE_VERIFICATION = new ConstraintType("AGE_VERIFICATION", 0, "ageVerification");
    public static final ConstraintType ASSERT_TRUE = new ConstraintType("ASSERT_TRUE", 1, "assertTrue");
    public static final ConstraintType EQUALS_TO = new ConstraintType("EQUALS_TO", 2, "equalsTo");
    public static final ConstraintType LENGTH = new ConstraintType("LENGTH", 3, "length");
    public static final ConstraintType MAX = new ConstraintType("MAX", 4, "max");
    public static final ConstraintType MIN = new ConstraintType("MIN", 5, "min");
    public static final ConstraintType MIN_DATE = new ConstraintType("MIN_DATE", 6, "minDate");
    public static final ConstraintType PAST_OR_PRESENT = new ConstraintType("PAST_OR_PRESENT", 7, "pastOrPresent");
    public static final ConstraintType PATTERN = new ConstraintType("PATTERN", 8, "pattern");
    public static final ConstraintType REQUIRED = new ConstraintType("REQUIRED", 9, "required");
    public static final ConstraintType VALID_DATE = new ConstraintType("VALID_DATE", 10, "validDate");
    public static final ConstraintType OVO_FUTURE_DATE = new ConstraintType("OVO_FUTURE_DATE", 11, "ovoFutureDate");

    private static final /* synthetic */ ConstraintType[] $values() {
        return new ConstraintType[]{AGE_VERIFICATION, ASSERT_TRUE, EQUALS_TO, LENGTH, MAX, MIN, MIN_DATE, PAST_OR_PRESENT, PATTERN, REQUIRED, VALID_DATE, OVO_FUTURE_DATE};
    }

    static {
        ConstraintType[] constraintTypeArr$values = $values();
        $VALUES = constraintTypeArr$values;
        $ENTRIES = b.a(constraintTypeArr$values);
        CREATOR = new Parcelable.Creator<ConstraintType>() { // from class: com.ovolab.asw.consumer2.forms.models.constraint.variant.ConstraintType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConstraintType createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return ConstraintType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ConstraintType[] newArray(int i11) {
                return new ConstraintType[i11];
            }
        };
    }

    private ConstraintType(String str, int i11, String str2) {
        this.type = str2;
    }

    public static a<ConstraintType> getEntries() {
        return $ENTRIES;
    }

    public static ConstraintType valueOf(String str) {
        return (ConstraintType) Enum.valueOf(ConstraintType.class, str);
    }

    public static ConstraintType[] values() {
        return (ConstraintType[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
