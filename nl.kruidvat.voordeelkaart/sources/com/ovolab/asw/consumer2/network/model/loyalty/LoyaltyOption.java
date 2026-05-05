package com.ovolab.asw.consumer2.network.model.loyalty;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LoyaltyOption.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyOption;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "DIGITAL_LOYALTY", "PHYSICAL_LOYALTY", "NO_LOYALTY", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LoyaltyOption implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ LoyaltyOption[] $VALUES;
    public static final Parcelable.Creator<LoyaltyOption> CREATOR;

    @SerializedName("DIGITAL_LOYALTY")
    public static final LoyaltyOption DIGITAL_LOYALTY = new LoyaltyOption("DIGITAL_LOYALTY", 0);

    @SerializedName("PHYSICAL_LOYALTY")
    public static final LoyaltyOption PHYSICAL_LOYALTY = new LoyaltyOption("PHYSICAL_LOYALTY", 1);

    @SerializedName("NO_LOYALTY")
    public static final LoyaltyOption NO_LOYALTY = new LoyaltyOption("NO_LOYALTY", 2);

    private static final /* synthetic */ LoyaltyOption[] $values() {
        return new LoyaltyOption[]{DIGITAL_LOYALTY, PHYSICAL_LOYALTY, NO_LOYALTY};
    }

    static {
        LoyaltyOption[] loyaltyOptionArr$values = $values();
        $VALUES = loyaltyOptionArr$values;
        $ENTRIES = b.a(loyaltyOptionArr$values);
        CREATOR = new Parcelable.Creator<LoyaltyOption>() { // from class: com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyOption.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LoyaltyOption createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return LoyaltyOption.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final LoyaltyOption[] newArray(int i11) {
                return new LoyaltyOption[i11];
            }
        };
    }

    private LoyaltyOption(String str, int i11) {
    }

    public static a<LoyaltyOption> getEntries() {
        return $ENTRIES;
    }

    public static LoyaltyOption valueOf(String str) {
        return (LoyaltyOption) Enum.valueOf(LoyaltyOption.class, str);
    }

    public static LoyaltyOption[] values() {
        return (LoyaltyOption[]) $VALUES.clone();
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
