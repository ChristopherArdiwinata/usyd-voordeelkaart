package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BuyBoxOffer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J@\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;", "Landroid/os/Parcelable;", "", "earliestDays", "", "earliestDeliveryDate", "latestDays", "latestDeliveryDate", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/DeliveryTime;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getEarliestDays", "Ljava/lang/String;", "getEarliestDeliveryDate", "getLatestDays", "getLatestDeliveryDate", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryTime implements Parcelable {
    public static final Parcelable.Creator<DeliveryTime> CREATOR = new Creator();

    @SerializedName("earliestDays")
    private final Integer earliestDays;

    @SerializedName("earliestDeliveryDate")
    private final String earliestDeliveryDate;

    @SerializedName("latestDays")
    private final Integer latestDays;

    @SerializedName("latestDeliveryDate")
    private final String latestDeliveryDate;

    /* JADX INFO: compiled from: BuyBoxOffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryTime> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryTime createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new DeliveryTime(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryTime[] newArray(int i11) {
            return new DeliveryTime[i11];
        }
    }

    public DeliveryTime(Integer num, String str, Integer num2, String str2) {
        this.earliestDays = num;
        this.earliestDeliveryDate = str;
        this.latestDays = num2;
        this.latestDeliveryDate = str2;
    }

    public static /* synthetic */ DeliveryTime copy$default(DeliveryTime deliveryTime, Integer num, String str, Integer num2, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = deliveryTime.earliestDays;
        }
        if ((i11 & 2) != 0) {
            str = deliveryTime.earliestDeliveryDate;
        }
        if ((i11 & 4) != 0) {
            num2 = deliveryTime.latestDays;
        }
        if ((i11 & 8) != 0) {
            str2 = deliveryTime.latestDeliveryDate;
        }
        return deliveryTime.copy(num, str, num2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getEarliestDays() {
        return this.earliestDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEarliestDeliveryDate() {
        return this.earliestDeliveryDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLatestDays() {
        return this.latestDays;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLatestDeliveryDate() {
        return this.latestDeliveryDate;
    }

    public final DeliveryTime copy(Integer earliestDays, String earliestDeliveryDate, Integer latestDays, String latestDeliveryDate) {
        return new DeliveryTime(earliestDays, earliestDeliveryDate, latestDays, latestDeliveryDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryTime)) {
            return false;
        }
        DeliveryTime deliveryTime = (DeliveryTime) other;
        return s.e(this.earliestDays, deliveryTime.earliestDays) && s.e(this.earliestDeliveryDate, deliveryTime.earliestDeliveryDate) && s.e(this.latestDays, deliveryTime.latestDays) && s.e(this.latestDeliveryDate, deliveryTime.latestDeliveryDate);
    }

    public final Integer getEarliestDays() {
        return this.earliestDays;
    }

    public final String getEarliestDeliveryDate() {
        return this.earliestDeliveryDate;
    }

    public final Integer getLatestDays() {
        return this.latestDays;
    }

    public final String getLatestDeliveryDate() {
        return this.latestDeliveryDate;
    }

    public int hashCode() {
        Integer num = this.earliestDays;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.earliestDeliveryDate;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.latestDays;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.latestDeliveryDate;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryTime(earliestDays=" + this.earliestDays + ", earliestDeliveryDate=" + this.earliestDeliveryDate + ", latestDays=" + this.latestDays + ", latestDeliveryDate=" + this.latestDeliveryDate + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.earliestDays;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.earliestDeliveryDate);
        Integer num2 = this.latestDays;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.latestDeliveryDate);
    }
}
