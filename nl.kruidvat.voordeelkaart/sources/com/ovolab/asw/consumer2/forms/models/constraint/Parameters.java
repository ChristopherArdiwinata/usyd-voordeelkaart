package com.ovolab.asw.consumer2.forms.models.constraint;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.q;

/* JADX INFO: compiled from: Constraint.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!Jl\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0018J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b/\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001fR$\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00104\u001a\u0004\b5\u0010!¨\u00066"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "Landroid/os/Parcelable;", "", "fieldCompare", "", "max", "min", "minDate", "regex", "Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;", "valuesCompare", "", "Lx60/q;", "flags", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;Ljava/util/List;)Lcom/ovolab/asw/consumer2/forms/models/constraint/Parameters;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFieldCompare", "Ljava/lang/Integer;", "getMax", "getMin", "getMinDate", "getRegex", "Lcom/ovolab/asw/consumer2/forms/models/constraint/ValuesCompare;", "getValuesCompare", "Ljava/util/List;", "getFlags", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Parameters implements Parcelable {
    public static final Parcelable.Creator<Parameters> CREATOR = new Creator();

    @SerializedName("fieldCompare")
    private final String fieldCompare;

    @SerializedName("flags")
    private final List<q> flags;

    @SerializedName("max")
    private final Integer max;

    @SerializedName("min")
    private final Integer min;

    @SerializedName("minDate")
    private final String minDate;

    @SerializedName("regex")
    private final String regex;

    @SerializedName("valuesCompare")
    private final ValuesCompare valuesCompare;

    /* JADX INFO: compiled from: Constraint.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Parameters> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Parameters createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ValuesCompare valuesCompareCreateFromParcel = parcel.readInt() == 0 ? null : ValuesCompare.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(parcel.readInt() == 0 ? null : q.valueOf(parcel.readString()));
                }
            }
            return new Parameters(string, numValueOf, numValueOf2, string2, string3, valuesCompareCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Parameters[] newArray(int i11) {
            return new Parameters[i11];
        }
    }

    public Parameters() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Parameters copy$default(Parameters parameters, String str, Integer num, Integer num2, String str2, String str3, ValuesCompare valuesCompare, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = parameters.fieldCompare;
        }
        if ((i11 & 2) != 0) {
            num = parameters.max;
        }
        if ((i11 & 4) != 0) {
            num2 = parameters.min;
        }
        if ((i11 & 8) != 0) {
            str2 = parameters.minDate;
        }
        if ((i11 & 16) != 0) {
            str3 = parameters.regex;
        }
        if ((i11 & 32) != 0) {
            valuesCompare = parameters.valuesCompare;
        }
        if ((i11 & 64) != 0) {
            list = parameters.flags;
        }
        ValuesCompare valuesCompare2 = valuesCompare;
        List list2 = list;
        String str4 = str3;
        Integer num3 = num2;
        return parameters.copy(str, num, num3, str2, str4, valuesCompare2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFieldCompare() {
        return this.fieldCompare;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMinDate() {
        return this.minDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ValuesCompare getValuesCompare() {
        return this.valuesCompare;
    }

    public final List<q> component7() {
        return this.flags;
    }

    public final Parameters copy(String fieldCompare, Integer max, Integer min, String minDate, String regex, ValuesCompare valuesCompare, List<? extends q> flags) {
        return new Parameters(fieldCompare, max, min, minDate, regex, valuesCompare, flags);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Parameters)) {
            return false;
        }
        Parameters parameters = (Parameters) other;
        return s.e(this.fieldCompare, parameters.fieldCompare) && s.e(this.max, parameters.max) && s.e(this.min, parameters.min) && s.e(this.minDate, parameters.minDate) && s.e(this.regex, parameters.regex) && s.e(this.valuesCompare, parameters.valuesCompare) && s.e(this.flags, parameters.flags);
    }

    public final String getFieldCompare() {
        return this.fieldCompare;
    }

    public final List<q> getFlags() {
        return this.flags;
    }

    public final Integer getMax() {
        return this.max;
    }

    public final Integer getMin() {
        return this.min;
    }

    public final String getMinDate() {
        return this.minDate;
    }

    public final String getRegex() {
        return this.regex;
    }

    public final ValuesCompare getValuesCompare() {
        return this.valuesCompare;
    }

    public int hashCode() {
        String str = this.fieldCompare;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.max;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.min;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.minDate;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.regex;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ValuesCompare valuesCompare = this.valuesCompare;
        int iHashCode6 = (iHashCode5 + (valuesCompare == null ? 0 : valuesCompare.hashCode())) * 31;
        List<q> list = this.flags;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "Parameters(fieldCompare=" + this.fieldCompare + ", max=" + this.max + ", min=" + this.min + ", minDate=" + this.minDate + ", regex=" + this.regex + ", valuesCompare=" + this.valuesCompare + ", flags=" + this.flags + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.fieldCompare);
        Integer num = this.max;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.min;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.minDate);
        dest.writeString(this.regex);
        ValuesCompare valuesCompare = this.valuesCompare;
        if (valuesCompare == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            valuesCompare.writeToParcel(dest, flags);
        }
        List<q> list = this.flags;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        for (q qVar : list) {
            if (qVar == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(qVar.name());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Parameters(String str, Integer num, Integer num2, String str2, String str3, ValuesCompare valuesCompare, List<? extends q> list) {
        this.fieldCompare = str;
        this.max = num;
        this.min = num2;
        this.minDate = str2;
        this.regex = str3;
        this.valuesCompare = valuesCompare;
        this.flags = list;
    }

    public /* synthetic */ Parameters(String str, Integer num, Integer num2, String str2, String str3, ValuesCompare valuesCompare, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : num2, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : valuesCompare, (i11 & 64) != 0 ? null : list);
    }
}
