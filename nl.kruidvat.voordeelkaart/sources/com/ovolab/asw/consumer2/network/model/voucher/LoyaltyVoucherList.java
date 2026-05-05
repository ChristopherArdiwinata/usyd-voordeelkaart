package com.ovolab.asw.consumer2.network.model.voucher;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: LoyaltyVoucher.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucherList;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucher;", "loyaltyVouchers", "Lcom/ovolab/asw/consumer2/network/model/Price;", "totalAmount", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;)Lcom/ovolab/asw/consumer2/network/model/voucher/LoyaltyVoucherList;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getLoyaltyVouchers", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getTotalAmount", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LoyaltyVoucherList implements Parcelable {
    public static final Parcelable.Creator<LoyaltyVoucherList> CREATOR = new Creator();

    @SerializedName("loyaltyVouchers")
    private final List<LoyaltyVoucher> loyaltyVouchers;

    @SerializedName("totalAmount")
    private final Price totalAmount;

    /* JADX INFO: compiled from: LoyaltyVoucher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<LoyaltyVoucherList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyVoucherList createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(LoyaltyVoucher.CREATOR.createFromParcel(parcel));
                }
            }
            return new LoyaltyVoucherList(arrayList, parcel.readInt() != 0 ? Price.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LoyaltyVoucherList[] newArray(int i11) {
            return new LoyaltyVoucherList[i11];
        }
    }

    public LoyaltyVoucherList(List<LoyaltyVoucher> list, Price price) {
        this.loyaltyVouchers = list;
        this.totalAmount = price;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoyaltyVoucherList copy$default(LoyaltyVoucherList loyaltyVoucherList, List list, Price price, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = loyaltyVoucherList.loyaltyVouchers;
        }
        if ((i11 & 2) != 0) {
            price = loyaltyVoucherList.totalAmount;
        }
        return loyaltyVoucherList.copy(list, price);
    }

    public final List<LoyaltyVoucher> component1() {
        return this.loyaltyVouchers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getTotalAmount() {
        return this.totalAmount;
    }

    public final LoyaltyVoucherList copy(List<LoyaltyVoucher> loyaltyVouchers, Price totalAmount) {
        return new LoyaltyVoucherList(loyaltyVouchers, totalAmount);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoyaltyVoucherList)) {
            return false;
        }
        LoyaltyVoucherList loyaltyVoucherList = (LoyaltyVoucherList) other;
        return s.e(this.loyaltyVouchers, loyaltyVoucherList.loyaltyVouchers) && s.e(this.totalAmount, loyaltyVoucherList.totalAmount);
    }

    public final List<LoyaltyVoucher> getLoyaltyVouchers() {
        return this.loyaltyVouchers;
    }

    public final Price getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        List<LoyaltyVoucher> list = this.loyaltyVouchers;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Price price = this.totalAmount;
        return iHashCode + (price != null ? price.hashCode() : 0);
    }

    public String toString() {
        return "LoyaltyVoucherList(loyaltyVouchers=" + this.loyaltyVouchers + ", totalAmount=" + this.totalAmount + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<LoyaltyVoucher> list = this.loyaltyVouchers;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<LoyaltyVoucher> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Price price = this.totalAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ LoyaltyVoucherList(List list, Price price, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : price);
    }
}
