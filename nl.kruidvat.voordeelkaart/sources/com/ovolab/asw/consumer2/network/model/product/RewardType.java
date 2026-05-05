package com.ovolab.asw.consumer2.network.model.product;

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
/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/RewardType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "NEW_PRICE", "AMOUNT_OFF", "PERCENT_DISCOUNT", "PERCENT_OFF", "FREE_ITEM", "EARN_POINTS", "COUPON", "TARGET_MESSAGE", "GWP", "XPLUSONE", "DISCOUNT", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class RewardType implements Parcelable {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ RewardType[] $VALUES;
    public static final Parcelable.Creator<RewardType> CREATOR;

    @SerializedName("NEW_PRICE")
    public static final RewardType NEW_PRICE = new RewardType("NEW_PRICE", 0);

    @SerializedName("AMOUNT_OFF")
    public static final RewardType AMOUNT_OFF = new RewardType("AMOUNT_OFF", 1);

    @SerializedName("PERCENT_DISCOUNT")
    public static final RewardType PERCENT_DISCOUNT = new RewardType("PERCENT_DISCOUNT", 2);

    @SerializedName("PERCENT_OFF")
    public static final RewardType PERCENT_OFF = new RewardType("PERCENT_OFF", 3);

    @SerializedName("FREE_ITEM")
    public static final RewardType FREE_ITEM = new RewardType("FREE_ITEM", 4);

    @SerializedName("EARN_POINTS")
    public static final RewardType EARN_POINTS = new RewardType("EARN_POINTS", 5);

    @SerializedName("COUPON")
    public static final RewardType COUPON = new RewardType("COUPON", 6);

    @SerializedName("TARGET_MESSAGE")
    public static final RewardType TARGET_MESSAGE = new RewardType("TARGET_MESSAGE", 7);

    @SerializedName("GWP")
    public static final RewardType GWP = new RewardType("GWP", 8);

    @SerializedName("XPLUSONE")
    public static final RewardType XPLUSONE = new RewardType("XPLUSONE", 9);

    @SerializedName("DISCOUNT")
    public static final RewardType DISCOUNT = new RewardType("DISCOUNT", 10);

    private static final /* synthetic */ RewardType[] $values() {
        return new RewardType[]{NEW_PRICE, AMOUNT_OFF, PERCENT_DISCOUNT, PERCENT_OFF, FREE_ITEM, EARN_POINTS, COUPON, TARGET_MESSAGE, GWP, XPLUSONE, DISCOUNT};
    }

    static {
        RewardType[] rewardTypeArr$values = $values();
        $VALUES = rewardTypeArr$values;
        $ENTRIES = b.a(rewardTypeArr$values);
        CREATOR = new Parcelable.Creator<RewardType>() { // from class: com.ovolab.asw.consumer2.network.model.product.RewardType.Creator
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RewardType createFromParcel(Parcel parcel) {
                s.i(parcel, "parcel");
                return RewardType.valueOf(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RewardType[] newArray(int i11) {
                return new RewardType[i11];
            }
        };
    }

    private RewardType(String str, int i11) {
    }

    public static a<RewardType> getEntries() {
        return $ENTRIES;
    }

    public static RewardType valueOf(String str) {
        return (RewardType) Enum.valueOf(RewardType.class, str);
    }

    public static RewardType[] values() {
        return (RewardType[]) $VALUES.clone();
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
