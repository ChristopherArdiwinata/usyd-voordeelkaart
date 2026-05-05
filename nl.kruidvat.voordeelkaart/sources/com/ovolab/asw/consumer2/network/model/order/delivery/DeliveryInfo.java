package com.ovolab.asw.consumer2.network.model.order.delivery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.store.StoreStockCartEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\"Jv\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0019J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b&\u0010\u0017J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b2\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010 R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\"¨\u00067"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "Landroid/os/Parcelable;", "", "carbonFootprint", "deliveryPromise", "deliveryPromiseStart", "deliveryPromiseEnd", "status", "restrictingActor", "", "totalUnavailableQuantity", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntry;", "availableStock", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCarbonFootprint", "getDeliveryPromise", "getDeliveryPromiseStart", "getDeliveryPromiseEnd", "getStatus", "getRestrictingActor", "Ljava/lang/Integer;", "getTotalUnavailableQuantity", "Ljava/util/List;", "getAvailableStock", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryInfo implements Parcelable {
    public static final Parcelable.Creator<DeliveryInfo> CREATOR = new Creator();

    @SerializedName("availableStock")
    private final List<StoreStockCartEntry> availableStock;

    @SerializedName("carbonFootprint")
    private final String carbonFootprint;

    @SerializedName("deliveryPromise")
    private final String deliveryPromise;

    @SerializedName("deliveryPromiseEnd")
    private final String deliveryPromiseEnd;

    @SerializedName("deliveryPromiseStart")
    private final String deliveryPromiseStart;

    @SerializedName("restrictingActor")
    private final String restrictingActor;

    @SerializedName("status")
    private final String status;

    @SerializedName("totalUnavailableQuantity")
    private final Integer totalUnavailableQuantity;

    /* JADX INFO: compiled from: DeliveryInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryInfo createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            ArrayList arrayList = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(StoreStockCartEntry.CREATOR.createFromParcel(parcel));
                }
            }
            return new DeliveryInfo(string, string2, string3, string4, string5, string6, numValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryInfo[] newArray(int i11) {
            return new DeliveryInfo[i11];
        }
    }

    public DeliveryInfo(String str, String str2, String str3, String str4, String str5, String str6, Integer num, List<StoreStockCartEntry> list) {
        this.carbonFootprint = str;
        this.deliveryPromise = str2;
        this.deliveryPromiseStart = str3;
        this.deliveryPromiseEnd = str4;
        this.status = str5;
        this.restrictingActor = str6;
        this.totalUnavailableQuantity = num;
        this.availableStock = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryInfo copy$default(DeliveryInfo deliveryInfo, String str, String str2, String str3, String str4, String str5, String str6, Integer num, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = deliveryInfo.carbonFootprint;
        }
        if ((i11 & 2) != 0) {
            str2 = deliveryInfo.deliveryPromise;
        }
        if ((i11 & 4) != 0) {
            str3 = deliveryInfo.deliveryPromiseStart;
        }
        if ((i11 & 8) != 0) {
            str4 = deliveryInfo.deliveryPromiseEnd;
        }
        if ((i11 & 16) != 0) {
            str5 = deliveryInfo.status;
        }
        if ((i11 & 32) != 0) {
            str6 = deliveryInfo.restrictingActor;
        }
        if ((i11 & 64) != 0) {
            num = deliveryInfo.totalUnavailableQuantity;
        }
        if ((i11 & 128) != 0) {
            list = deliveryInfo.availableStock;
        }
        Integer num2 = num;
        List list2 = list;
        String str7 = str5;
        String str8 = str6;
        return deliveryInfo.copy(str, str2, str3, str4, str7, str8, num2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarbonFootprint() {
        return this.carbonFootprint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRestrictingActor() {
        return this.restrictingActor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getTotalUnavailableQuantity() {
        return this.totalUnavailableQuantity;
    }

    public final List<StoreStockCartEntry> component8() {
        return this.availableStock;
    }

    public final DeliveryInfo copy(String carbonFootprint, String deliveryPromise, String deliveryPromiseStart, String deliveryPromiseEnd, String status, String restrictingActor, Integer totalUnavailableQuantity, List<StoreStockCartEntry> availableStock) {
        return new DeliveryInfo(carbonFootprint, deliveryPromise, deliveryPromiseStart, deliveryPromiseEnd, status, restrictingActor, totalUnavailableQuantity, availableStock);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryInfo)) {
            return false;
        }
        DeliveryInfo deliveryInfo = (DeliveryInfo) other;
        return s.e(this.carbonFootprint, deliveryInfo.carbonFootprint) && s.e(this.deliveryPromise, deliveryInfo.deliveryPromise) && s.e(this.deliveryPromiseStart, deliveryInfo.deliveryPromiseStart) && s.e(this.deliveryPromiseEnd, deliveryInfo.deliveryPromiseEnd) && s.e(this.status, deliveryInfo.status) && s.e(this.restrictingActor, deliveryInfo.restrictingActor) && s.e(this.totalUnavailableQuantity, deliveryInfo.totalUnavailableQuantity) && s.e(this.availableStock, deliveryInfo.availableStock);
    }

    public final List<StoreStockCartEntry> getAvailableStock() {
        return this.availableStock;
    }

    public final String getCarbonFootprint() {
        return this.carbonFootprint;
    }

    public final String getDeliveryPromise() {
        return this.deliveryPromise;
    }

    public final String getDeliveryPromiseEnd() {
        return this.deliveryPromiseEnd;
    }

    public final String getDeliveryPromiseStart() {
        return this.deliveryPromiseStart;
    }

    public final String getRestrictingActor() {
        return this.restrictingActor;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getTotalUnavailableQuantity() {
        return this.totalUnavailableQuantity;
    }

    public int hashCode() {
        String str = this.carbonFootprint;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deliveryPromise;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryPromiseStart;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deliveryPromiseEnd;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.restrictingActor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.totalUnavailableQuantity;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        List<StoreStockCartEntry> list = this.availableStock;
        return iHashCode7 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryInfo(carbonFootprint=" + this.carbonFootprint + ", deliveryPromise=" + this.deliveryPromise + ", deliveryPromiseStart=" + this.deliveryPromiseStart + ", deliveryPromiseEnd=" + this.deliveryPromiseEnd + ", status=" + this.status + ", restrictingActor=" + this.restrictingActor + ", totalUnavailableQuantity=" + this.totalUnavailableQuantity + ", availableStock=" + this.availableStock + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.carbonFootprint);
        dest.writeString(this.deliveryPromise);
        dest.writeString(this.deliveryPromiseStart);
        dest.writeString(this.deliveryPromiseEnd);
        dest.writeString(this.status);
        dest.writeString(this.restrictingActor);
        Integer num = this.totalUnavailableQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<StoreStockCartEntry> list = this.availableStock;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<StoreStockCartEntry> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ DeliveryInfo(String str, String str2, String str3, String str4, String str5, String str6, Integer num, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : num, (i11 & 128) != 0 ? null : list);
    }
}
