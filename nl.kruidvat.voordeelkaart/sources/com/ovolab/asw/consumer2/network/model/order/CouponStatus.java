package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CouponDetail.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "REJECTED", "ACTIVE", "INACTIVE", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CouponStatus implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CouponStatus[] $VALUES;
    public static final Parcelable.Creator<CouponStatus> CREATOR;
    public static final CouponStatus REJECTED = new CouponStatus("REJECTED", 0);
    public static final CouponStatus ACTIVE = new CouponStatus("ACTIVE", 1);
    public static final CouponStatus INACTIVE = new CouponStatus("INACTIVE", 2);

    private static final /* synthetic */ CouponStatus[] $values() {
        return new CouponStatus[]{REJECTED, ACTIVE, INACTIVE};
    }

    static {
        CouponStatus[] couponStatusArr$values = $values();
        $VALUES = couponStatusArr$values;
        $ENTRIES = b.a(couponStatusArr$values);
        CREATOR = new Parcelable.Creator<CouponStatus>() { // from class: com.ovolab.asw.consumer2.network.model.order.CouponStatus.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CouponStatus createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return CouponStatus.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CouponStatus[] newArray(int i11) {
                return new CouponStatus[i11];
            }
        };
    }

    private CouponStatus(String str, int i11) {
    }

    public static a<CouponStatus> getEntries() {
        return $ENTRIES;
    }

    public static CouponStatus valueOf(String str) {
        return (CouponStatus) Enum.valueOf(CouponStatus.class, str);
    }

    public static CouponStatus[] values() {
        return (CouponStatus[]) $VALUES.clone();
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
