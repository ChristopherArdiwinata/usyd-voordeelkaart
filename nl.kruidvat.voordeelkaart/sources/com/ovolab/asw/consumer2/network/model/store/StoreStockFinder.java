package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.DeprecatedPagination;
import com.ovolab.asw.consumer2.network.model.SortType;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: StoreStockFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\"J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\"J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b1\u00102J¬\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b5\u0010'J\u0010\u00106\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b6\u0010 J\u001a\u0010:\u001a\u0002092\b\u00108\u001a\u0004\u0018\u000107HÖ\u0003¢\u0006\u0004\b:\u0010;R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010<\u001a\u0004\b=\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010<\u001a\u0004\b>\u0010\"R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010<\u001a\u0004\b?\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b@\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010A\u001a\u0004\bB\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bD\u0010)R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010E\u001a\u0004\bF\u0010+R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010G\u001a\u0004\bH\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\bI\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010<\u001a\u0004\bJ\u0010\"R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010G\u001a\u0004\bK\u0010-R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010L\u001a\u0004\bM\u00102¨\u0006N"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "Landroid/os/Parcelable;", "", "boundEastLongitude", "boundNorthLatitude", "boundSouthLatitude", "boundWestLongitude", "", "locationText", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "pagination", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "sourceLatitude", "sourceLongitude", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "stores", "Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "facets", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/Facets;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Double;", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "component7", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component8", "()Ljava/util/List;", "component9", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/Facets;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinder;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Double;", "getBoundEastLongitude", "getBoundNorthLatitude", "getBoundSouthLatitude", "getBoundWestLongitude", "Ljava/lang/String;", "getLocationText", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "getPagination", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "Ljava/util/List;", "getSorts", "getSourceLatitude", "getSourceLongitude", "getStores", "Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "getFacets", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStockFinder implements Parcelable {
    public static final Parcelable.Creator<StoreStockFinder> CREATOR = new Creator();

    @SerializedName("boundEastLongitude")
    private final Double boundEastLongitude;

    @SerializedName("boundNorthLatitude")
    private final Double boundNorthLatitude;

    @SerializedName("boundSouthLatitude")
    private final Double boundSouthLatitude;

    @SerializedName("boundWestLongitude")
    private final Double boundWestLongitude;

    @SerializedName("facets")
    private final Facets facets;

    @SerializedName("locationText")
    private final String locationText;

    @SerializedName("pagination")
    private final DeprecatedPagination pagination;

    @SerializedName("product")
    private final Product product;

    @SerializedName("sorts")
    private final List<SortType> sorts;

    @SerializedName("sourceLatitude")
    private final Double sourceLatitude;

    @SerializedName("sourceLongitude")
    private final Double sourceLongitude;

    @SerializedName("stores")
    private final List<StoreStock> stores;

    /* JADX INFO: compiled from: StoreStockFinder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStockFinder> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockFinder createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf4 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string = parcel.readString();
            DeprecatedPagination deprecatedPaginationCreateFromParcel = parcel.readInt() == 0 ? null : DeprecatedPagination.CREATOR.createFromParcel(parcel);
            Product productCreateFromParcel = parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel);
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
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                arrayList2 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(StoreStock.CREATOR.createFromParcel(parcel));
                }
            }
            return new StoreStockFinder(dValueOf, dValueOf2, dValueOf3, dValueOf4, string, deprecatedPaginationCreateFromParcel, productCreateFromParcel, arrayList, dValueOf5, dValueOf6, arrayList2, parcel.readInt() != 0 ? Facets.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStockFinder[] newArray(int i11) {
            return new StoreStockFinder[i11];
        }
    }

    public StoreStockFinder(Double d11, Double d12, Double d13, Double d14, String str, DeprecatedPagination deprecatedPagination, Product product, List<SortType> list, Double d15, Double d16, List<StoreStock> list2, Facets facets) {
        this.boundEastLongitude = d11;
        this.boundNorthLatitude = d12;
        this.boundSouthLatitude = d13;
        this.boundWestLongitude = d14;
        this.locationText = str;
        this.pagination = deprecatedPagination;
        this.product = product;
        this.sorts = list;
        this.sourceLatitude = d15;
        this.sourceLongitude = d16;
        this.stores = list2;
        this.facets = facets;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreStockFinder copy$default(StoreStockFinder storeStockFinder, Double d11, Double d12, Double d13, Double d14, String str, DeprecatedPagination deprecatedPagination, Product product, List list, Double d15, Double d16, List list2, Facets facets, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d11 = storeStockFinder.boundEastLongitude;
        }
        if ((i11 & 2) != 0) {
            d12 = storeStockFinder.boundNorthLatitude;
        }
        if ((i11 & 4) != 0) {
            d13 = storeStockFinder.boundSouthLatitude;
        }
        if ((i11 & 8) != 0) {
            d14 = storeStockFinder.boundWestLongitude;
        }
        if ((i11 & 16) != 0) {
            str = storeStockFinder.locationText;
        }
        if ((i11 & 32) != 0) {
            deprecatedPagination = storeStockFinder.pagination;
        }
        if ((i11 & 64) != 0) {
            product = storeStockFinder.product;
        }
        if ((i11 & 128) != 0) {
            list = storeStockFinder.sorts;
        }
        if ((i11 & 256) != 0) {
            d15 = storeStockFinder.sourceLatitude;
        }
        if ((i11 & 512) != 0) {
            d16 = storeStockFinder.sourceLongitude;
        }
        if ((i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            list2 = storeStockFinder.stores;
        }
        if ((i11 & 2048) != 0) {
            facets = storeStockFinder.facets;
        }
        List list3 = list2;
        Facets facets2 = facets;
        Double d17 = d15;
        Double d18 = d16;
        Product product2 = product;
        List list4 = list;
        String str2 = str;
        DeprecatedPagination deprecatedPagination2 = deprecatedPagination;
        return storeStockFinder.copy(d11, d12, d13, d14, str2, deprecatedPagination2, product2, list4, d17, d18, list3, facets2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getBoundEastLongitude() {
        return this.boundEastLongitude;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getSourceLongitude() {
        return this.sourceLongitude;
    }

    public final List<StoreStock> component11() {
        return this.stores;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Facets getFacets() {
        return this.facets;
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

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    public final List<SortType> component8() {
        return this.sorts;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getSourceLatitude() {
        return this.sourceLatitude;
    }

    public final StoreStockFinder copy(Double boundEastLongitude, Double boundNorthLatitude, Double boundSouthLatitude, Double boundWestLongitude, String locationText, DeprecatedPagination pagination, Product product, List<SortType> sorts, Double sourceLatitude, Double sourceLongitude, List<StoreStock> stores, Facets facets) {
        return new StoreStockFinder(boundEastLongitude, boundNorthLatitude, boundSouthLatitude, boundWestLongitude, locationText, pagination, product, sorts, sourceLatitude, sourceLongitude, stores, facets);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStockFinder)) {
            return false;
        }
        StoreStockFinder storeStockFinder = (StoreStockFinder) other;
        return s.e(this.boundEastLongitude, storeStockFinder.boundEastLongitude) && s.e(this.boundNorthLatitude, storeStockFinder.boundNorthLatitude) && s.e(this.boundSouthLatitude, storeStockFinder.boundSouthLatitude) && s.e(this.boundWestLongitude, storeStockFinder.boundWestLongitude) && s.e(this.locationText, storeStockFinder.locationText) && s.e(this.pagination, storeStockFinder.pagination) && s.e(this.product, storeStockFinder.product) && s.e(this.sorts, storeStockFinder.sorts) && s.e(this.sourceLatitude, storeStockFinder.sourceLatitude) && s.e(this.sourceLongitude, storeStockFinder.sourceLongitude) && s.e(this.stores, storeStockFinder.stores) && s.e(this.facets, storeStockFinder.facets);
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

    public final Facets getFacets() {
        return this.facets;
    }

    public final String getLocationText() {
        return this.locationText;
    }

    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final Product getProduct() {
        return this.product;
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

    public final List<StoreStock> getStores() {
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
        Product product = this.product;
        int iHashCode7 = (iHashCode6 + (product == null ? 0 : product.hashCode())) * 31;
        List<SortType> list = this.sorts;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Double d15 = this.sourceLatitude;
        int iHashCode9 = (iHashCode8 + (d15 == null ? 0 : d15.hashCode())) * 31;
        Double d16 = this.sourceLongitude;
        int iHashCode10 = (iHashCode9 + (d16 == null ? 0 : d16.hashCode())) * 31;
        List<StoreStock> list2 = this.stores;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Facets facets = this.facets;
        return iHashCode11 + (facets != null ? facets.hashCode() : 0);
    }

    public String toString() {
        return "StoreStockFinder(boundEastLongitude=" + this.boundEastLongitude + ", boundNorthLatitude=" + this.boundNorthLatitude + ", boundSouthLatitude=" + this.boundSouthLatitude + ", boundWestLongitude=" + this.boundWestLongitude + ", locationText=" + this.locationText + ", pagination=" + this.pagination + ", product=" + this.product + ", sorts=" + this.sorts + ", sourceLatitude=" + this.sourceLatitude + ", sourceLongitude=" + this.sourceLongitude + ", stores=" + this.stores + ", facets=" + this.facets + ')';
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
        Product product = this.product;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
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
        List<StoreStock> list2 = this.stores;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<StoreStock> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Facets facets = this.facets;
        if (facets == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            facets.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ StoreStockFinder(Double d11, Double d12, Double d13, Double d14, String str, DeprecatedPagination deprecatedPagination, Product product, List list, Double d15, Double d16, List list2, Facets facets, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(d11, d12, d13, d14, str, deprecatedPagination, product, list, d15, d16, list2, (i11 & 2048) != 0 ? null : facets);
    }
}
