package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.product.GiftStock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStockCart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J@\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0015R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b&\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0018¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntries;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntry;", "entriesWithStock", "Lcom/ovolab/asw/consumer2/network/model/product/GiftStock;", "giftInfoExternalStock", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "store", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "component3", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "copy", "(Ljava/util/List;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntries;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getEntriesWithStock", "getGiftInfoExternalStock", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getStore", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockCartEntries implements Parcelable {
    public static final Parcelable.Creator<StoreStockCartEntries> CREATOR = new Creator();

    @SerializedName("entriesWithStock")
    private final List<StoreStockCartEntry> entriesWithStock;

    @SerializedName("giftInfoExternalStock")
    private final List<GiftStock> giftInfoExternalStock;

    @SerializedName("store")
    private final StoreStock store;

    /* JADX INFO: compiled from: StoreStockCart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStockCartEntries> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockCartEntries createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(StoreStockCartEntry.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(GiftStock.CREATOR.createFromParcel(parcel));
                }
            }
            return new StoreStockCartEntries(arrayList, arrayList2, parcel.readInt() != 0 ? StoreStock.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockCartEntries[] newArray(int i11) {
            return new StoreStockCartEntries[i11];
        }
    }

    public StoreStockCartEntries(List<StoreStockCartEntry> list, List<GiftStock> list2, StoreStock storeStock) {
        this.entriesWithStock = list;
        this.giftInfoExternalStock = list2;
        this.store = storeStock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreStockCartEntries copy$default(StoreStockCartEntries storeStockCartEntries, List list, List list2, StoreStock storeStock, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = storeStockCartEntries.entriesWithStock;
        }
        if ((i11 & 2) != 0) {
            list2 = storeStockCartEntries.giftInfoExternalStock;
        }
        if ((i11 & 4) != 0) {
            storeStock = storeStockCartEntries.store;
        }
        return storeStockCartEntries.copy(list, list2, storeStock);
    }

    public final List<StoreStockCartEntry> component1() {
        return this.entriesWithStock;
    }

    public final List<GiftStock> component2() {
        return this.giftInfoExternalStock;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StoreStock getStore() {
        return this.store;
    }

    public final StoreStockCartEntries copy(List<StoreStockCartEntry> entriesWithStock, List<GiftStock> giftInfoExternalStock, StoreStock store) {
        return new StoreStockCartEntries(entriesWithStock, giftInfoExternalStock, store);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStockCartEntries)) {
            return false;
        }
        StoreStockCartEntries storeStockCartEntries = (StoreStockCartEntries) other;
        return s.e(this.entriesWithStock, storeStockCartEntries.entriesWithStock) && s.e(this.giftInfoExternalStock, storeStockCartEntries.giftInfoExternalStock) && s.e(this.store, storeStockCartEntries.store);
    }

    public final List<StoreStockCartEntry> getEntriesWithStock() {
        return this.entriesWithStock;
    }

    public final List<GiftStock> getGiftInfoExternalStock() {
        return this.giftInfoExternalStock;
    }

    public final StoreStock getStore() {
        return this.store;
    }

    public int hashCode() {
        List<StoreStockCartEntry> list = this.entriesWithStock;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GiftStock> list2 = this.giftInfoExternalStock;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        StoreStock storeStock = this.store;
        return iHashCode2 + (storeStock != null ? storeStock.hashCode() : 0);
    }

    public String toString() {
        return "StoreStockCartEntries(entriesWithStock=" + this.entriesWithStock + ", giftInfoExternalStock=" + this.giftInfoExternalStock + ", store=" + this.store + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<StoreStockCartEntry> list = this.entriesWithStock;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<StoreStockCartEntry> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<GiftStock> list2 = this.giftInfoExternalStock;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<GiftStock> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        StoreStock storeStock = this.store;
        if (storeStock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStock.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ StoreStockCartEntries(List list, List list2, StoreStock storeStock, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : list2, storeStock);
    }
}
