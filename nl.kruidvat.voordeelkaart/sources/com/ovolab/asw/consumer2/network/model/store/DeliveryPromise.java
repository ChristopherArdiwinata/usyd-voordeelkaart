package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: DeliveryPromise.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0018\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0012\u0010)\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0088\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b-\u0010 J\u0010\u0010.\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b.\u0010\u001cJ\u001a\u00101\u001a\u00020\u00062\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b1\u00102R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00105\u001a\u0004\b6\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b9\u0010\"R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b:\u0010 R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010&R\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010;\u001a\u0004\b=\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b>\u0010 R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b@\u0010*¨\u0006A"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "Landroid/os/Parcelable;", "", "deliveryCost", "", "deliveryOption", "", "fallback", "grayedOut", "id", "", "Lcom/ovolab/asw/consumer2/network/model/store/Info;", "infos", "Lcom/ovolab/asw/consumer2/network/model/store/ItemPromise;", "itemPromises", "promiseStatus", "Lcom/ovolab/asw/consumer2/network/model/store/PromisedTimeslot;", "promisedTimeslot", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/PromisedTimeslot;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "component9", "()Lcom/ovolab/asw/consumer2/network/model/store/PromisedTimeslot;", "copy", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/PromisedTimeslot;)Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getDeliveryCost", "Ljava/lang/String;", "getDeliveryOption", "Ljava/lang/Boolean;", "getFallback", "getGrayedOut", "getId", "Ljava/util/List;", "getInfos", "getItemPromises", "getPromiseStatus", "Lcom/ovolab/asw/consumer2/network/model/store/PromisedTimeslot;", "getPromisedTimeslot", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeliveryPromise implements Parcelable {
    public static final Parcelable.Creator<DeliveryPromise> CREATOR = new Creator();

    @SerializedName("deliveryCost")
    private final Double deliveryCost;

    @SerializedName("deliveryOption")
    private final String deliveryOption;

    @SerializedName("fallback")
    private final Boolean fallback;

    @SerializedName("grayedOut")
    private final Boolean grayedOut;

    @SerializedName("id")
    private final String id;

    @SerializedName("infos")
    private final List<Info> infos;

    @SerializedName("itemPromises")
    private final List<ItemPromise> itemPromises;

    @SerializedName("promiseStatus")
    private final String promiseStatus;

    @SerializedName("promisedTimeslot")
    private final PromisedTimeslot promisedTimeslot;

    /* JADX INFO: compiled from: DeliveryPromise.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeliveryPromise> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryPromise createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(Info.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(ItemPromise.CREATOR.createFromParcel(parcel));
                }
            }
            return new DeliveryPromise(dValueOf, string, boolValueOf, boolValueOf2, string2, arrayList, arrayList2, parcel.readString(), parcel.readInt() != 0 ? PromisedTimeslot.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeliveryPromise[] newArray(int i11) {
            return new DeliveryPromise[i11];
        }
    }

    public DeliveryPromise() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeliveryPromise copy$default(DeliveryPromise deliveryPromise, Double d11, String str, Boolean bool, Boolean bool2, String str2, List list, List list2, String str3, PromisedTimeslot promisedTimeslot, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = deliveryPromise.deliveryCost;
        }
        if ((i11 & 2) != 0) {
            str = deliveryPromise.deliveryOption;
        }
        if ((i11 & 4) != 0) {
            bool = deliveryPromise.fallback;
        }
        if ((i11 & 8) != 0) {
            bool2 = deliveryPromise.grayedOut;
        }
        if ((i11 & 16) != 0) {
            str2 = deliveryPromise.id;
        }
        if ((i11 & 32) != 0) {
            list = deliveryPromise.infos;
        }
        if ((i11 & 64) != 0) {
            list2 = deliveryPromise.itemPromises;
        }
        if ((i11 & 128) != 0) {
            str3 = deliveryPromise.promiseStatus;
        }
        if ((i11 & 256) != 0) {
            promisedTimeslot = deliveryPromise.promisedTimeslot;
        }
        String str4 = str3;
        PromisedTimeslot promisedTimeslot2 = promisedTimeslot;
        List list3 = list;
        List list4 = list2;
        String str5 = str2;
        Boolean bool3 = bool;
        return deliveryPromise.copy(d11, str, bool3, bool2, str5, list3, list4, str4, promisedTimeslot2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getDeliveryCost() {
        return this.deliveryCost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeliveryOption() {
        return this.deliveryOption;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getFallback() {
        return this.fallback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getGrayedOut() {
        return this.grayedOut;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<Info> component6() {
        return this.infos;
    }

    public final List<ItemPromise> component7() {
        return this.itemPromises;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPromiseStatus() {
        return this.promiseStatus;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final PromisedTimeslot getPromisedTimeslot() {
        return this.promisedTimeslot;
    }

    public final DeliveryPromise copy(Double deliveryCost, String deliveryOption, Boolean fallback, Boolean grayedOut, String id2, List<Info> infos, List<ItemPromise> itemPromises, String promiseStatus, PromisedTimeslot promisedTimeslot) {
        return new DeliveryPromise(deliveryCost, deliveryOption, fallback, grayedOut, id2, infos, itemPromises, promiseStatus, promisedTimeslot);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeliveryPromise)) {
            return false;
        }
        DeliveryPromise deliveryPromise = (DeliveryPromise) other;
        return s.e(this.deliveryCost, deliveryPromise.deliveryCost) && s.e(this.deliveryOption, deliveryPromise.deliveryOption) && s.e(this.fallback, deliveryPromise.fallback) && s.e(this.grayedOut, deliveryPromise.grayedOut) && s.e(this.id, deliveryPromise.id) && s.e(this.infos, deliveryPromise.infos) && s.e(this.itemPromises, deliveryPromise.itemPromises) && s.e(this.promiseStatus, deliveryPromise.promiseStatus) && s.e(this.promisedTimeslot, deliveryPromise.promisedTimeslot);
    }

    public final Double getDeliveryCost() {
        return this.deliveryCost;
    }

    public final String getDeliveryOption() {
        return this.deliveryOption;
    }

    public final Boolean getFallback() {
        return this.fallback;
    }

    public final Boolean getGrayedOut() {
        return this.grayedOut;
    }

    public final String getId() {
        return this.id;
    }

    public final List<Info> getInfos() {
        return this.infos;
    }

    public final List<ItemPromise> getItemPromises() {
        return this.itemPromises;
    }

    public final String getPromiseStatus() {
        return this.promiseStatus;
    }

    public final PromisedTimeslot getPromisedTimeslot() {
        return this.promisedTimeslot;
    }

    public int hashCode() {
        Double d11 = this.deliveryCost;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        String str = this.deliveryOption;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.fallback;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.grayedOut;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.id;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Info> list = this.infos;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<ItemPromise> list2 = this.itemPromises;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.promiseStatus;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PromisedTimeslot promisedTimeslot = this.promisedTimeslot;
        return iHashCode8 + (promisedTimeslot != null ? promisedTimeslot.hashCode() : 0);
    }

    public String toString() {
        return "DeliveryPromise(deliveryCost=" + this.deliveryCost + ", deliveryOption=" + this.deliveryOption + ", fallback=" + this.fallback + ", grayedOut=" + this.grayedOut + ", id=" + this.id + ", infos=" + this.infos + ", itemPromises=" + this.itemPromises + ", promiseStatus=" + this.promiseStatus + ", promisedTimeslot=" + this.promisedTimeslot + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.deliveryCost;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.deliveryOption);
        Boolean bool = this.fallback;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.grayedOut;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.id);
        List<Info> list = this.infos;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Info> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<ItemPromise> list2 = this.itemPromises;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<ItemPromise> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.promiseStatus);
        PromisedTimeslot promisedTimeslot = this.promisedTimeslot;
        if (promisedTimeslot == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promisedTimeslot.writeToParcel(dest, flags);
        }
    }

    public DeliveryPromise(Double d11, String str, Boolean bool, Boolean bool2, String str2, List<Info> list, List<ItemPromise> list2, String str3, PromisedTimeslot promisedTimeslot) {
        this.deliveryCost = d11;
        this.deliveryOption = str;
        this.fallback = bool;
        this.grayedOut = bool2;
        this.id = str2;
        this.infos = list;
        this.itemPromises = list2;
        this.promiseStatus = str3;
        this.promisedTimeslot = promisedTimeslot;
    }

    public /* synthetic */ DeliveryPromise(Double d11, String str, Boolean bool, Boolean bool2, String str2, List list, List list2, String str3, PromisedTimeslot promisedTimeslot, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : d11, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : bool2, (i11 & 16) != 0 ? null : str2, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : list2, (i11 & 128) != 0 ? null : str3, (i11 & 256) != 0 ? null : promisedTimeslot);
    }
}
