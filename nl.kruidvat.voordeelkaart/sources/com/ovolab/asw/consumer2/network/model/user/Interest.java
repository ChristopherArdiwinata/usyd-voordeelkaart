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
/* JADX INFO: compiled from: Interest.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/Interest;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "BABY", "HEALTH", "BEAUTY", "MANCARE", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Interest implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Interest[] $VALUES;
    public static final Parcelable.Creator<Interest> CREATOR;

    @SerializedName("BABY")
    public static final Interest BABY = new Interest("BABY", 0);

    @SerializedName("HEALTH")
    public static final Interest HEALTH = new Interest("HEALTH", 1);

    @SerializedName("BEAUTY")
    public static final Interest BEAUTY = new Interest("BEAUTY", 2);

    @SerializedName("MANCARE")
    public static final Interest MANCARE = new Interest("MANCARE", 3);

    private static final /* synthetic */ Interest[] $values() {
        return new Interest[]{BABY, HEALTH, BEAUTY, MANCARE};
    }

    static {
        Interest[] interestArr$values = $values();
        $VALUES = interestArr$values;
        $ENTRIES = b.a(interestArr$values);
        CREATOR = new Parcelable.Creator<Interest>() { // from class: com.ovolab.asw.consumer2.network.model.user.Interest.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Interest createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return Interest.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Interest[] newArray(int i11) {
                return new Interest[i11];
            }
        };
    }

    private Interest(String str, int i11) {
    }

    public static a<Interest> getEntries() {
        return $ENTRIES;
    }

    public static Interest valueOf(String str) {
        return (Interest) Enum.valueOf(Interest.class, str);
    }

    public static Interest[] values() {
        return (Interest[]) $VALUES.clone();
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
