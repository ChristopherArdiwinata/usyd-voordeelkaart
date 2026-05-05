package com.ovolab.asw.consumer2.network.model.user;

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
/* JADX INFO: compiled from: MaritalStatus.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/MaritalStatus;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "DIVORCED", "MARRIED", "PARTNER", "SEPARATED", "SINGLE", "WIDOWED", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MaritalStatus implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MaritalStatus[] $VALUES;
    public static final Parcelable.Creator<MaritalStatus> CREATOR;

    @SerializedName("DIVORCED")
    public static final MaritalStatus DIVORCED = new MaritalStatus("DIVORCED", 0);

    @SerializedName("MARRIED")
    public static final MaritalStatus MARRIED = new MaritalStatus("MARRIED", 1);

    @SerializedName("PARTNER")
    public static final MaritalStatus PARTNER = new MaritalStatus("PARTNER", 2);

    @SerializedName("SEPARATED")
    public static final MaritalStatus SEPARATED = new MaritalStatus("SEPARATED", 3);

    @SerializedName("SINGLE")
    public static final MaritalStatus SINGLE = new MaritalStatus("SINGLE", 4);

    @SerializedName("WIDOWED")
    public static final MaritalStatus WIDOWED = new MaritalStatus("WIDOWED", 5);

    private static final /* synthetic */ MaritalStatus[] $values() {
        return new MaritalStatus[]{DIVORCED, MARRIED, PARTNER, SEPARATED, SINGLE, WIDOWED};
    }

    static {
        MaritalStatus[] maritalStatusArr$values = $values();
        $VALUES = maritalStatusArr$values;
        $ENTRIES = b.a(maritalStatusArr$values);
        CREATOR = new Parcelable.Creator<MaritalStatus>() { // from class: com.ovolab.asw.consumer2.network.model.user.MaritalStatus.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MaritalStatus createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return MaritalStatus.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MaritalStatus[] newArray(int i11) {
                return new MaritalStatus[i11];
            }
        };
    }

    private MaritalStatus(String str, int i11) {
    }

    public static a<MaritalStatus> getEntries() {
        return $ENTRIES;
    }

    public static MaritalStatus valueOf(String str) {
        return (MaritalStatus) Enum.valueOf(MaritalStatus.class, str);
    }

    public static MaritalStatus[] values() {
        return (MaritalStatus[]) $VALUES.clone();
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
