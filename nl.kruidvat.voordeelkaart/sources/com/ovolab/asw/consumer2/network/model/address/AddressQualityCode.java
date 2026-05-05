package com.ovolab.asw.consumer2.network.model.address;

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
/* JADX INFO: compiled from: AddressQuality.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/AddressQualityCode;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "UNVERIFIED", "VERIFIED", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class AddressQualityCode implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ AddressQualityCode[] $VALUES;
    public static final Parcelable.Creator<AddressQualityCode> CREATOR;

    @SerializedName("Unverified")
    public static final AddressQualityCode UNVERIFIED = new AddressQualityCode("UNVERIFIED", 0);

    @SerializedName("Verified match")
    public static final AddressQualityCode VERIFIED = new AddressQualityCode("VERIFIED", 1);

    private static final /* synthetic */ AddressQualityCode[] $values() {
        return new AddressQualityCode[]{UNVERIFIED, VERIFIED};
    }

    static {
        AddressQualityCode[] addressQualityCodeArr$values = $values();
        $VALUES = addressQualityCodeArr$values;
        $ENTRIES = b.a(addressQualityCodeArr$values);
        CREATOR = new Parcelable.Creator<AddressQualityCode>() { // from class: com.ovolab.asw.consumer2.network.model.address.AddressQualityCode.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddressQualityCode createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return AddressQualityCode.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AddressQualityCode[] newArray(int i11) {
                return new AddressQualityCode[i11];
            }
        };
    }

    private AddressQualityCode(String str, int i11) {
    }

    public static a<AddressQualityCode> getEntries() {
        return $ENTRIES;
    }

    public static AddressQualityCode valueOf(String str) {
        return (AddressQualityCode) Enum.valueOf(AddressQualityCode.class, str);
    }

    public static AddressQualityCode[] values() {
        return (AddressQualityCode[]) $VALUES.clone();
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
