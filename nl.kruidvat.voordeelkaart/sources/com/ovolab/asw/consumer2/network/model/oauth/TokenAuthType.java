package com.ovolab.asw.consumer2.network.model.oauth;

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
/* JADX INFO: compiled from: TokenAuthType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/oauth/TokenAuthType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "GUEST", "USER", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class TokenAuthType implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ TokenAuthType[] $VALUES;
    public static final Parcelable.Creator<TokenAuthType> CREATOR;

    @SerializedName("GUEST")
    public static final TokenAuthType GUEST = new TokenAuthType("GUEST", 0);

    @SerializedName("USER")
    public static final TokenAuthType USER = new TokenAuthType("USER", 1);

    private static final /* synthetic */ TokenAuthType[] $values() {
        return new TokenAuthType[]{GUEST, USER};
    }

    static {
        TokenAuthType[] tokenAuthTypeArr$values = $values();
        $VALUES = tokenAuthTypeArr$values;
        $ENTRIES = b.a(tokenAuthTypeArr$values);
        CREATOR = new Parcelable.Creator<TokenAuthType>() { // from class: com.ovolab.asw.consumer2.network.model.oauth.TokenAuthType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TokenAuthType createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return TokenAuthType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TokenAuthType[] newArray(int i11) {
                return new TokenAuthType[i11];
            }
        };
    }

    private TokenAuthType(String str, int i11) {
    }

    public static a<TokenAuthType> getEntries() {
        return $ENTRIES;
    }

    public static TokenAuthType valueOf(String str) {
        return (TokenAuthType) Enum.valueOf(TokenAuthType.class, str);
    }

    public static TokenAuthType[] values() {
        return (TokenAuthType[]) $VALUES.clone();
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
