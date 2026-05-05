package com.ovolab.asw.consumer2.network.model.cart;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Cart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J@\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0014J\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b)\u0010\u0016¨\u0006*"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/PurchasedVipRewards;", "Landroid/os/Parcelable;", "", "code", "", "points", "Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;", "type", "quantity", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/cart/PurchasedVipRewards;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Ljava/lang/Integer;", "getPoints", "Lcom/ovolab/asw/consumer2/network/model/cart/VipRewardType;", "getType", "getQuantity", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PurchasedVipRewards implements Parcelable {
    public static final Parcelable.Creator<PurchasedVipRewards> CREATOR = new Creator();
    private final String code;
    private final Integer points;
    private final Integer quantity;
    private final VipRewardType type;

    /* JADX INFO: compiled from: Cart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PurchasedVipRewards> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PurchasedVipRewards createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new PurchasedVipRewards(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : VipRewardType.valueOf(parcel.readString()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PurchasedVipRewards[] newArray(int i11) {
            return new PurchasedVipRewards[i11];
        }
    }

    public PurchasedVipRewards() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PurchasedVipRewards copy$default(PurchasedVipRewards purchasedVipRewards, String str, Integer num, VipRewardType vipRewardType, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = purchasedVipRewards.code;
        }
        if ((i11 & 2) != 0) {
            num = purchasedVipRewards.points;
        }
        if ((i11 & 4) != 0) {
            vipRewardType = purchasedVipRewards.type;
        }
        if ((i11 & 8) != 0) {
            num2 = purchasedVipRewards.quantity;
        }
        return purchasedVipRewards.copy(str, num, vipRewardType, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VipRewardType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    public final PurchasedVipRewards copy(String code, Integer points, VipRewardType type, Integer quantity) {
        return new PurchasedVipRewards(code, points, type, quantity);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchasedVipRewards)) {
            return false;
        }
        PurchasedVipRewards purchasedVipRewards = (PurchasedVipRewards) other;
        return s.e(this.code, purchasedVipRewards.code) && s.e(this.points, purchasedVipRewards.points) && this.type == purchasedVipRewards.type && s.e(this.quantity, purchasedVipRewards.quantity);
    }

    public final String getCode() {
        return this.code;
    }

    public final Integer getPoints() {
        return this.points;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final VipRewardType getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.points;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        VipRewardType vipRewardType = this.type;
        int iHashCode3 = (iHashCode2 + (vipRewardType == null ? 0 : vipRewardType.hashCode())) * 31;
        Integer num2 = this.quantity;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PurchasedVipRewards(code=" + this.code + ", points=" + this.points + ", type=" + this.type + ", quantity=" + this.quantity + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.code);
        Integer num = this.points;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        VipRewardType vipRewardType = this.type;
        if (vipRewardType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(vipRewardType.name());
        }
        Integer num2 = this.quantity;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public PurchasedVipRewards(String str, Integer num, VipRewardType vipRewardType, Integer num2) {
        this.code = str;
        this.points = num;
        this.type = vipRewardType;
        this.quantity = num2;
    }

    public /* synthetic */ PurchasedVipRewards(String str, Integer num, VipRewardType vipRewardType, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : vipRewardType, (i11 & 8) != 0 ? null : num2);
    }
}
