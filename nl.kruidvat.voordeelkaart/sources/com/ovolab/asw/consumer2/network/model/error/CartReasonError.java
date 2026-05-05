package com.ovolab.asw.consumer2.network.model.error;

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
/* JADX INFO: compiled from: CartError.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/error/CartReasonError;", "Landroid/os/Parcelable;", "", "", "reason", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getReason", "()Ljava/lang/String;", "NOT_FOUND", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CartReasonError implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CartReasonError[] $VALUES;
    public static final Parcelable.Creator<CartReasonError> CREATOR;

    @SerializedName("notFound")
    public static final CartReasonError NOT_FOUND = new CartReasonError("NOT_FOUND", 0, "notFound");
    private final String reason;

    private static final /* synthetic */ CartReasonError[] $values() {
        return new CartReasonError[]{NOT_FOUND};
    }

    static {
        CartReasonError[] cartReasonErrorArr$values = $values();
        $VALUES = cartReasonErrorArr$values;
        $ENTRIES = b.a(cartReasonErrorArr$values);
        CREATOR = new Parcelable.Creator<CartReasonError>() { // from class: com.ovolab.asw.consumer2.network.model.error.CartReasonError.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CartReasonError createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return CartReasonError.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CartReasonError[] newArray(int i11) {
                return new CartReasonError[i11];
            }
        };
    }

    private CartReasonError(String str, int i11, String str2) {
        this.reason = str2;
    }

    public static a<CartReasonError> getEntries() {
        return $ENTRIES;
    }

    public static CartReasonError valueOf(String str) {
        return (CartReasonError) Enum.valueOf(CartReasonError.class, str);
    }

    public static CartReasonError[] values() {
        return (CartReasonError[]) $VALUES.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getReason() {
        return this.reason;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(name());
    }
}
