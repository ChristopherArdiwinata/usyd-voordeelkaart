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

/* JADX INFO: compiled from: PickupStoreResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "deliveryPromises", "Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;", "pickupLocation", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;)Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getDeliveryPromises", "Lcom/ovolab/asw/consumer2/network/model/store/PickupLocation;", "getPickupLocation", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class PickupStoreResponse implements Parcelable {
    public static final Parcelable.Creator<PickupStoreResponse> CREATOR = new Creator();

    @SerializedName("deliveryPromises")
    private final List<DeliveryPromise> deliveryPromises;

    @SerializedName("pickupLocation")
    private final PickupLocation pickupLocation;

    /* JADX INFO: compiled from: PickupStoreResponse.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<PickupStoreResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupStoreResponse createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(DeliveryPromise.CREATOR.createFromParcel(parcel));
                }
            }
            return new PickupStoreResponse(arrayList, parcel.readInt() != 0 ? PickupLocation.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PickupStoreResponse[] newArray(int i11) {
            return new PickupStoreResponse[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PickupStoreResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupStoreResponse copy$default(PickupStoreResponse pickupStoreResponse, List list, PickupLocation pickupLocation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = pickupStoreResponse.deliveryPromises;
        }
        if ((i11 & 2) != 0) {
            pickupLocation = pickupStoreResponse.pickupLocation;
        }
        return pickupStoreResponse.copy(list, pickupLocation);
    }

    public final List<DeliveryPromise> component1() {
        return this.deliveryPromises;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PickupLocation getPickupLocation() {
        return this.pickupLocation;
    }

    public final PickupStoreResponse copy(List<DeliveryPromise> deliveryPromises, PickupLocation pickupLocation) {
        return new PickupStoreResponse(deliveryPromises, pickupLocation);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupStoreResponse)) {
            return false;
        }
        PickupStoreResponse pickupStoreResponse = (PickupStoreResponse) other;
        return s.e(this.deliveryPromises, pickupStoreResponse.deliveryPromises) && s.e(this.pickupLocation, pickupStoreResponse.pickupLocation);
    }

    public final List<DeliveryPromise> getDeliveryPromises() {
        return this.deliveryPromises;
    }

    public final PickupLocation getPickupLocation() {
        return this.pickupLocation;
    }

    public int hashCode() {
        List<DeliveryPromise> list = this.deliveryPromises;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PickupLocation pickupLocation = this.pickupLocation;
        return iHashCode + (pickupLocation != null ? pickupLocation.hashCode() : 0);
    }

    public String toString() {
        return "PickupStoreResponse(deliveryPromises=" + this.deliveryPromises + ", pickupLocation=" + this.pickupLocation + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<DeliveryPromise> list = this.deliveryPromises;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<DeliveryPromise> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        PickupLocation pickupLocation = this.pickupLocation;
        if (pickupLocation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pickupLocation.writeToParcel(dest, flags);
        }
    }

    public PickupStoreResponse(List<DeliveryPromise> list, PickupLocation pickupLocation) {
        this.deliveryPromises = list;
        this.pickupLocation = pickupLocation;
    }

    public /* synthetic */ PickupStoreResponse(List list, PickupLocation pickupLocation, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : pickupLocation);
    }
}
