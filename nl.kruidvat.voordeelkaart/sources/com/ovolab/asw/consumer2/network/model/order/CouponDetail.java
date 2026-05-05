package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CouponDetail.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019JL\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0016J\u0010\u0010 \u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b*\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b,\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/CouponDetail;", "Landroid/os/Parcelable;", "", "couponCode", "errorMessage", "", "percentageDiscountValue", "Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;", "status", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;Ljava/lang/Double;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;Ljava/lang/Double;)Lcom/ovolab/asw/consumer2/network/model/order/CouponDetail;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCouponCode", "getErrorMessage", "Ljava/lang/Double;", "getPercentageDiscountValue", "Lcom/ovolab/asw/consumer2/network/model/order/CouponStatus;", "getStatus", "getValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CouponDetail implements Parcelable {
    public static final Parcelable.Creator<CouponDetail> CREATOR = new Creator();

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("errorMessage")
    private final String errorMessage;

    @SerializedName("percentageDiscountValue")
    private final Double percentageDiscountValue;

    @SerializedName("status")
    private final CouponStatus status;

    @SerializedName("value")
    private final Double value;

    /* JADX INFO: compiled from: CouponDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CouponDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CouponDetail createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new CouponDetail(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readInt() == 0 ? null : CouponStatus.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? Double.valueOf(parcel.readDouble()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CouponDetail[] newArray(int i11) {
            return new CouponDetail[i11];
        }
    }

    public CouponDetail(String str, String str2, Double d11, CouponStatus couponStatus, Double d12) {
        this.couponCode = str;
        this.errorMessage = str2;
        this.percentageDiscountValue = d11;
        this.status = couponStatus;
        this.value = d12;
    }

    public static /* synthetic */ CouponDetail copy$default(CouponDetail couponDetail, String str, String str2, Double d11, CouponStatus couponStatus, Double d12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = couponDetail.couponCode;
        }
        if ((i11 & 2) != 0) {
            str2 = couponDetail.errorMessage;
        }
        if ((i11 & 4) != 0) {
            d11 = couponDetail.percentageDiscountValue;
        }
        if ((i11 & 8) != 0) {
            couponStatus = couponDetail.status;
        }
        if ((i11 & 16) != 0) {
            d12 = couponDetail.value;
        }
        Double d13 = d12;
        Double d14 = d11;
        return couponDetail.copy(str, str2, d14, couponStatus, d13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getPercentageDiscountValue() {
        return this.percentageDiscountValue;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CouponStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getValue() {
        return this.value;
    }

    public final CouponDetail copy(String couponCode, String errorMessage, Double percentageDiscountValue, CouponStatus status, Double value) {
        return new CouponDetail(couponCode, errorMessage, percentageDiscountValue, status, value);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CouponDetail)) {
            return false;
        }
        CouponDetail couponDetail = (CouponDetail) other;
        return s.e(this.couponCode, couponDetail.couponCode) && s.e(this.errorMessage, couponDetail.errorMessage) && s.e(this.percentageDiscountValue, couponDetail.percentageDiscountValue) && this.status == couponDetail.status && s.e(this.value, couponDetail.value);
    }

    public final String getCouponCode() {
        return this.couponCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Double getPercentageDiscountValue() {
        return this.percentageDiscountValue;
    }

    public final CouponStatus getStatus() {
        return this.status;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.couponCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d11 = this.percentageDiscountValue;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        CouponStatus couponStatus = this.status;
        int iHashCode4 = (iHashCode3 + (couponStatus == null ? 0 : couponStatus.hashCode())) * 31;
        Double d12 = this.value;
        return iHashCode4 + (d12 != null ? d12.hashCode() : 0);
    }

    public String toString() {
        return "CouponDetail(couponCode=" + this.couponCode + ", errorMessage=" + this.errorMessage + ", percentageDiscountValue=" + this.percentageDiscountValue + ", status=" + this.status + ", value=" + this.value + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.couponCode);
        dest.writeString(this.errorMessage);
        Double d11 = this.percentageDiscountValue;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        CouponStatus couponStatus = this.status;
        if (couponStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            couponStatus.writeToParcel(dest, flags);
        }
        Double d12 = this.value;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
    }
}
