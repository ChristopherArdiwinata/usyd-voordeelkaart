package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.DeprecatedPagination;
import com.ovolab.asw.consumer2.network.model.SortType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStockFinderCart.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001eJ\u0018\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010'J\u0094\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b-\u0010#J\u0010\u0010.\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b.\u0010\u001cJ\u001a\u00102\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/HÖ\u0003¢\u0006\u0004\b2\u00103R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010\u001eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b7\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00104\u001a\u0004\b8\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010#R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010%R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010'R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b?\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b@\u0010\u001eR\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\bA\u0010'¨\u0006B"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinderCart;", "Landroid/os/Parcelable;", "", "boundEastLongitude", "boundNorthLatitude", "boundSouthLatitude", "boundWestLongitude", "", "locationText", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "pagination", "", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "sourceLatitude", "sourceLongitude", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockCartEntries;", "stores", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "component7", "()Ljava/util/List;", "component8", "component9", "component10", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinderCart;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getBoundEastLongitude", "getBoundNorthLatitude", "getBoundSouthLatitude", "getBoundWestLongitude", "Ljava/lang/String;", "getLocationText", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "getPagination", "Ljava/util/List;", "getSorts", "getSourceLatitude", "getSourceLongitude", "getStores", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockFinderCart implements Parcelable {
    public static final Parcelable.Creator<StoreStockFinderCart> CREATOR = new Creator();

    @SerializedName("boundEastLongitude")
    private final Double boundEastLongitude;

    @SerializedName("boundNorthLatitude")
    private final Double boundNorthLatitude;

    @SerializedName("boundSouthLatitude")
    private final Double boundSouthLatitude;

    @SerializedName("boundWestLongitude")
    private final Double boundWestLongitude;

    @SerializedName("locationText")
    private final String locationText;

    @SerializedName("pagination")
    private final DeprecatedPagination pagination;

    @SerializedName("sorts")
    private final List<SortType> sorts;

    @SerializedName("sourceLatitude")
    private final Double sourceLatitude;

    @SerializedName("sourceLongitude")
    private final Double sourceLongitude;

    @SerializedName("stores")
    private final List<StoreStockCartEntries> stores;

    /* JADX INFO: compiled from: StoreStockFinderCart.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStockFinderCart> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockFinderCart createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            ArrayList arrayList2 = null;
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string = parcel.readString();
            DeprecatedPagination deprecatedPaginationCreateFromParcel = parcel.readInt() == 0 ? null : DeprecatedPagination.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(SortType.CREATOR.createFromParcel(parcel));
                }
            }
            Double dValueOf5 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf6 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(StoreStockCartEntries.CREATOR.createFromParcel(parcel));
                }
            }
            return new StoreStockFinderCart(dValueOf, dValueOf2, dValueOf3, dValueOf4, string, deprecatedPaginationCreateFromParcel, arrayList, dValueOf5, dValueOf6, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockFinderCart[] newArray(int i11) {
            return new StoreStockFinderCart[i11];
        }
    }

    public StoreStockFinderCart(Double d11, Double d12, Double d13, Double d14, String str, DeprecatedPagination deprecatedPagination, List<SortType> list, Double d15, Double d16, List<StoreStockCartEntries> list2) {
        this.boundEastLongitude = d11;
        this.boundNorthLatitude = d12;
        this.boundSouthLatitude = d13;
        this.boundWestLongitude = d14;
        this.locationText = str;
        this.pagination = deprecatedPagination;
        this.sorts = list;
        this.sourceLatitude = d15;
        this.sourceLongitude = d16;
        this.stores = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreStockFinderCart copy$default(StoreStockFinderCart storeStockFinderCart, Double d11, Double d12, Double d13, Double d14, String str, DeprecatedPagination deprecatedPagination, List list, Double d15, Double d16, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = storeStockFinderCart.boundEastLongitude;
        }
        if ((i11 & 2) != 0) {
            d12 = storeStockFinderCart.boundNorthLatitude;
        }
        if ((i11 & 4) != 0) {
            d13 = storeStockFinderCart.boundSouthLatitude;
        }
        if ((i11 & 8) != 0) {
            d14 = storeStockFinderCart.boundWestLongitude;
        }
        if ((i11 & 16) != 0) {
            str = storeStockFinderCart.locationText;
        }
        if ((i11 & 32) != 0) {
            deprecatedPagination = storeStockFinderCart.pagination;
        }
        if ((i11 & 64) != 0) {
            list = storeStockFinderCart.sorts;
        }
        if ((i11 & 128) != 0) {
            d15 = storeStockFinderCart.sourceLatitude;
        }
        if ((i11 & 256) != 0) {
            d16 = storeStockFinderCart.sourceLongitude;
        }
        if ((i11 & 512) != 0) {
            list2 = storeStockFinderCart.stores;
        }
        Double d17 = d16;
        List list3 = list2;
        List list4 = list;
        Double d18 = d15;
        String str2 = str;
        DeprecatedPagination deprecatedPagination2 = deprecatedPagination;
        return storeStockFinderCart.copy(d11, d12, d13, d14, str2, deprecatedPagination2, list4, d18, d17, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getBoundEastLongitude() {
        return this.boundEastLongitude;
    }

    public final List<StoreStockCartEntries> component10() {
        return this.stores;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getBoundNorthLatitude() {
        return this.boundNorthLatitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getBoundSouthLatitude() {
        return this.boundSouthLatitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getBoundWestLongitude() {
        return this.boundWestLongitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocationText() {
        return this.locationText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<SortType> component7() {
        return this.sorts;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSourceLatitude() {
        return this.sourceLatitude;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getSourceLongitude() {
        return this.sourceLongitude;
    }

    public final StoreStockFinderCart copy(Double boundEastLongitude, Double boundNorthLatitude, Double boundSouthLatitude, Double boundWestLongitude, String locationText, DeprecatedPagination pagination, List<SortType> sorts, Double sourceLatitude, Double sourceLongitude, List<StoreStockCartEntries> stores) {
        return new StoreStockFinderCart(boundEastLongitude, boundNorthLatitude, boundSouthLatitude, boundWestLongitude, locationText, pagination, sorts, sourceLatitude, sourceLongitude, stores);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStockFinderCart)) {
            return false;
        }
        StoreStockFinderCart storeStockFinderCart = (StoreStockFinderCart) other;
        return s.e(this.boundEastLongitude, storeStockFinderCart.boundEastLongitude) && s.e(this.boundNorthLatitude, storeStockFinderCart.boundNorthLatitude) && s.e(this.boundSouthLatitude, storeStockFinderCart.boundSouthLatitude) && s.e(this.boundWestLongitude, storeStockFinderCart.boundWestLongitude) && s.e(this.locationText, storeStockFinderCart.locationText) && s.e(this.pagination, storeStockFinderCart.pagination) && s.e(this.sorts, storeStockFinderCart.sorts) && s.e(this.sourceLatitude, storeStockFinderCart.sourceLatitude) && s.e(this.sourceLongitude, storeStockFinderCart.sourceLongitude) && s.e(this.stores, storeStockFinderCart.stores);
    }

    public final Double getBoundEastLongitude() {
        return this.boundEastLongitude;
    }

    public final Double getBoundNorthLatitude() {
        return this.boundNorthLatitude;
    }

    public final Double getBoundSouthLatitude() {
        return this.boundSouthLatitude;
    }

    public final Double getBoundWestLongitude() {
        return this.boundWestLongitude;
    }

    public final String getLocationText() {
        return this.locationText;
    }

    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<SortType> getSorts() {
        return this.sorts;
    }

    public final Double getSourceLatitude() {
        return this.sourceLatitude;
    }

    public final Double getSourceLongitude() {
        return this.sourceLongitude;
    }

    public final List<StoreStockCartEntries> getStores() {
        return this.stores;
    }

    public int hashCode() {
        Double d11 = this.boundEastLongitude;
        int iHashCode = (d11 == null ? 0 : d11.hashCode()) * 31;
        Double d12 = this.boundNorthLatitude;
        int iHashCode2 = (iHashCode + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.boundSouthLatitude;
        int iHashCode3 = (iHashCode2 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Double d14 = this.boundWestLongitude;
        int iHashCode4 = (iHashCode3 + (d14 == null ? 0 : d14.hashCode())) * 31;
        String str = this.locationText;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        DeprecatedPagination deprecatedPagination = this.pagination;
        int iHashCode6 = (iHashCode5 + (deprecatedPagination == null ? 0 : deprecatedPagination.hashCode())) * 31;
        List<SortType> list = this.sorts;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        Double d15 = this.sourceLatitude;
        int iHashCode8 = (iHashCode7 + (d15 == null ? 0 : d15.hashCode())) * 31;
        Double d16 = this.sourceLongitude;
        int iHashCode9 = (iHashCode8 + (d16 == null ? 0 : d16.hashCode())) * 31;
        List<StoreStockCartEntries> list2 = this.stores;
        return iHashCode9 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "StoreStockFinderCart(boundEastLongitude=" + this.boundEastLongitude + ", boundNorthLatitude=" + this.boundNorthLatitude + ", boundSouthLatitude=" + this.boundSouthLatitude + ", boundWestLongitude=" + this.boundWestLongitude + ", locationText=" + this.locationText + ", pagination=" + this.pagination + ", sorts=" + this.sorts + ", sourceLatitude=" + this.sourceLatitude + ", sourceLongitude=" + this.sourceLongitude + ", stores=" + this.stores + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Double d11 = this.boundEastLongitude;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Double d12 = this.boundNorthLatitude;
        if (d12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d12.doubleValue());
        }
        Double d13 = this.boundSouthLatitude;
        if (d13 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d13.doubleValue());
        }
        Double d14 = this.boundWestLongitude;
        if (d14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d14.doubleValue());
        }
        dest.writeString(this.locationText);
        DeprecatedPagination deprecatedPagination = this.pagination;
        if (deprecatedPagination == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deprecatedPagination.writeToParcel(dest, flags);
        }
        List<SortType> list = this.sorts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<SortType> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Double d15 = this.sourceLatitude;
        if (d15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d15.doubleValue());
        }
        Double d16 = this.sourceLongitude;
        if (d16 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d16.doubleValue());
        }
        List<StoreStockCartEntries> list2 = this.stores;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<StoreStockCartEntries> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }
}
