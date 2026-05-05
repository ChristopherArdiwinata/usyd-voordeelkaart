package com.ovolab.asw.consumer2.network.model.product;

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

/* JADX INFO: compiled from: ProductsPurchased.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J^\u0010 \u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001dR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b1\u0010\u0019R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010+\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/ProductsPurchased;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Breadcrumb;", "breadcrumbs", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "currentQuery", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "pagination", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "products", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Query;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/product/Query;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "component4", "component5", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Query;Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;Ljava/util/List;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/ProductsPurchased;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBreadcrumbs", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "getCurrentQuery", "Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "getPagination", "getSorts", "getProducts", "setProducts", "(Ljava/util/List;)V", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductsPurchased implements Parcelable {
    public static final Parcelable.Creator<ProductsPurchased> CREATOR = new Creator();

    @SerializedName("breadcrumbs")
    private final List<Breadcrumb> breadcrumbs;

    @SerializedName("currentQuery")
    private final Query currentQuery;

    @SerializedName("pagination")
    private final DeprecatedPagination pagination;

    @SerializedName("products")
    private List<Product> products;

    @SerializedName("sorts")
    private final List<SortType> sorts;

    /* JADX INFO: compiled from: ProductsPurchased.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ProductsPurchased> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductsPurchased createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            s.i(parcel, "parcel");
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList4.add(Breadcrumb.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList4;
            }
            Query queryCreateFromParcel = parcel.readInt() == 0 ? null : Query.CREATOR.createFromParcel(parcel);
            DeprecatedPagination deprecatedPaginationCreateFromParcel = parcel.readInt() == 0 ? null : DeprecatedPagination.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList5.add(SortType.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList5;
            }
            if (parcel.readInt() != 0) {
                int i15 = parcel.readInt();
                arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(Product.CREATOR.createFromParcel(parcel));
                }
            }
            return new ProductsPurchased(arrayList, queryCreateFromParcel, deprecatedPaginationCreateFromParcel, arrayList2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductsPurchased[] newArray(int i11) {
            return new ProductsPurchased[i11];
        }
    }

    public ProductsPurchased(List<Breadcrumb> list, Query query, DeprecatedPagination deprecatedPagination, List<SortType> list2, List<Product> list3) {
        this.breadcrumbs = list;
        this.currentQuery = query;
        this.pagination = deprecatedPagination;
        this.sorts = list2;
        this.products = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsPurchased copy$default(ProductsPurchased productsPurchased, List list, Query query, DeprecatedPagination deprecatedPagination, List list2, List list3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = productsPurchased.breadcrumbs;
        }
        if ((i11 & 2) != 0) {
            query = productsPurchased.currentQuery;
        }
        if ((i11 & 4) != 0) {
            deprecatedPagination = productsPurchased.pagination;
        }
        if ((i11 & 8) != 0) {
            list2 = productsPurchased.sorts;
        }
        if ((i11 & 16) != 0) {
            list3 = productsPurchased.products;
        }
        List list4 = list3;
        DeprecatedPagination deprecatedPagination2 = deprecatedPagination;
        return productsPurchased.copy(list, query, deprecatedPagination2, list2, list4);
    }

    public final List<Breadcrumb> component1() {
        return this.breadcrumbs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Query getCurrentQuery() {
        return this.currentQuery;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<SortType> component4() {
        return this.sorts;
    }

    public final List<Product> component5() {
        return this.products;
    }

    public final ProductsPurchased copy(List<Breadcrumb> breadcrumbs, Query currentQuery, DeprecatedPagination pagination, List<SortType> sorts, List<Product> products) {
        return new ProductsPurchased(breadcrumbs, currentQuery, pagination, sorts, products);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsPurchased)) {
            return false;
        }
        ProductsPurchased productsPurchased = (ProductsPurchased) other;
        return s.e(this.breadcrumbs, productsPurchased.breadcrumbs) && s.e(this.currentQuery, productsPurchased.currentQuery) && s.e(this.pagination, productsPurchased.pagination) && s.e(this.sorts, productsPurchased.sorts) && s.e(this.products, productsPurchased.products);
    }

    public final List<Breadcrumb> getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final Query getCurrentQuery() {
        return this.currentQuery;
    }

    public final DeprecatedPagination getPagination() {
        return this.pagination;
    }

    public final List<Product> getProducts() {
        return this.products;
    }

    public final List<SortType> getSorts() {
        return this.sorts;
    }

    public int hashCode() {
        List<Breadcrumb> list = this.breadcrumbs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Query query = this.currentQuery;
        int iHashCode2 = (iHashCode + (query == null ? 0 : query.hashCode())) * 31;
        DeprecatedPagination deprecatedPagination = this.pagination;
        int iHashCode3 = (iHashCode2 + (deprecatedPagination == null ? 0 : deprecatedPagination.hashCode())) * 31;
        List<SortType> list2 = this.sorts;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Product> list3 = this.products;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setProducts(List<Product> list) {
        this.products = list;
    }

    public String toString() {
        return "ProductsPurchased(breadcrumbs=" + this.breadcrumbs + ", currentQuery=" + this.currentQuery + ", pagination=" + this.pagination + ", sorts=" + this.sorts + ", products=" + this.products + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Breadcrumb> list = this.breadcrumbs;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Breadcrumb> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Query query = this.currentQuery;
        if (query == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            query.writeToParcel(dest, flags);
        }
        DeprecatedPagination deprecatedPagination = this.pagination;
        if (deprecatedPagination == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deprecatedPagination.writeToParcel(dest, flags);
        }
        List<SortType> list2 = this.sorts;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<SortType> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<Product> list3 = this.products;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<Product> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }
}
