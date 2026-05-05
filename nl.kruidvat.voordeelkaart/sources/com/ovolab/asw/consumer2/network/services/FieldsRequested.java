package com.ovolab.asw.consumer2.network.services;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldsRequested.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "DEFAULT", "BASIC", "MINI_CART_POPUP", "FULL", "VARIANT_MATRIX", "VARIANT_SELECTOR", "PAYMENT", "PLP", "PRODUCT_CODES", "LIGHT", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FieldsRequested implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FieldsRequested[] $VALUES;
    public static final Parcelable.Creator<FieldsRequested> CREATOR;
    public static final FieldsRequested DEFAULT = new FieldsRequested("DEFAULT", 0);
    public static final FieldsRequested BASIC = new FieldsRequested("BASIC", 1);
    public static final FieldsRequested MINI_CART_POPUP = new FieldsRequested("MINI_CART_POPUP", 2);
    public static final FieldsRequested FULL = new FieldsRequested("FULL", 3);
    public static final FieldsRequested VARIANT_MATRIX = new FieldsRequested("VARIANT_MATRIX", 4);
    public static final FieldsRequested VARIANT_SELECTOR = new FieldsRequested("VARIANT_SELECTOR", 5);
    public static final FieldsRequested PAYMENT = new FieldsRequested("PAYMENT", 6);
    public static final FieldsRequested PLP = new FieldsRequested("PLP", 7);
    public static final FieldsRequested PRODUCT_CODES = new FieldsRequested("PRODUCT_CODES", 8);
    public static final FieldsRequested LIGHT = new FieldsRequested("LIGHT", 9);

    private static final /* synthetic */ FieldsRequested[] $values() {
        return new FieldsRequested[]{DEFAULT, BASIC, MINI_CART_POPUP, FULL, VARIANT_MATRIX, VARIANT_SELECTOR, PAYMENT, PLP, PRODUCT_CODES, LIGHT};
    }

    static {
        FieldsRequested[] fieldsRequestedArr$values = $values();
        $VALUES = fieldsRequestedArr$values;
        $ENTRIES = b.a(fieldsRequestedArr$values);
        CREATOR = new Parcelable.Creator<FieldsRequested>() { // from class: com.ovolab.asw.consumer2.network.services.FieldsRequested.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FieldsRequested createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return FieldsRequested.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final FieldsRequested[] newArray(int i11) {
                return new FieldsRequested[i11];
            }
        };
    }

    private FieldsRequested(String str, int i11) {
    }

    public static a<FieldsRequested> getEntries() {
        return $ENTRIES;
    }

    public static FieldsRequested valueOf(String str) {
        return (FieldsRequested) Enum.valueOf(FieldsRequested.class, str);
    }

    public static FieldsRequested[] values() {
        return (FieldsRequested[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
