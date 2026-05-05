package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Pagination;
import com.ovolab.asw.consumer2.network.model.SortType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CustomerInterestsSearchPage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J@\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b(\u0010\u0017¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/CustomerInterestsSearchPage;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "pagination", "", "Lcom/ovolab/asw/consumer2/network/model/product/ProductInterestRelation;", "results", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorts", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/Pagination;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/Pagination;", "component2", "()Ljava/util/List;", "component3", "copy", "(Lcom/ovolab/asw/consumer2/network/model/Pagination;Ljava/util/List;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/product/CustomerInterestsSearchPage;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "getPagination", "Ljava/util/List;", "getResults", "getSorts", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CustomerInterestsSearchPage implements Parcelable {
    public static final Parcelable.Creator<CustomerInterestsSearchPage> CREATOR = new Creator();

    @SerializedName("pagination")
    private final Pagination pagination;

    @SerializedName("results")
    private final List<ProductInterestRelation> results;

    @SerializedName("sorts")
    private final List<SortType> sorts;

    /* JADX INFO: compiled from: CustomerInterestsSearchPage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CustomerInterestsSearchPage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomerInterestsSearchPage createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            ArrayList arrayList2 = null;
            Pagination paginationCreateFromParcel = parcel.readInt() == 0 ? null : Pagination.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(ProductInterestRelation.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList3.add(SortType.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new CustomerInterestsSearchPage(paginationCreateFromParcel, arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CustomerInterestsSearchPage[] newArray(int i11) {
            return new CustomerInterestsSearchPage[i11];
        }
    }

    public CustomerInterestsSearchPage(Pagination pagination, List<ProductInterestRelation> list, List<SortType> list2) {
        this.pagination = pagination;
        this.results = list;
        this.sorts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomerInterestsSearchPage copy$default(CustomerInterestsSearchPage customerInterestsSearchPage, Pagination pagination, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pagination = customerInterestsSearchPage.pagination;
        }
        if ((i11 & 2) != 0) {
            list = customerInterestsSearchPage.results;
        }
        if ((i11 & 4) != 0) {
            list2 = customerInterestsSearchPage.sorts;
        }
        return customerInterestsSearchPage.copy(pagination, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    public final List<ProductInterestRelation> component2() {
        return this.results;
    }

    public final List<SortType> component3() {
        return this.sorts;
    }

    public final CustomerInterestsSearchPage copy(Pagination pagination, List<ProductInterestRelation> results, List<SortType> sorts) {
        return new CustomerInterestsSearchPage(pagination, results, sorts);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerInterestsSearchPage)) {
            return false;
        }
        CustomerInterestsSearchPage customerInterestsSearchPage = (CustomerInterestsSearchPage) other;
        return s.e(this.pagination, customerInterestsSearchPage.pagination) && s.e(this.results, customerInterestsSearchPage.results) && s.e(this.sorts, customerInterestsSearchPage.sorts);
    }

    public final Pagination getPagination() {
        return this.pagination;
    }

    public final List<ProductInterestRelation> getResults() {
        return this.results;
    }

    public final List<SortType> getSorts() {
        return this.sorts;
    }

    public int hashCode() {
        Pagination pagination = this.pagination;
        int iHashCode = (pagination == null ? 0 : pagination.hashCode()) * 31;
        List<ProductInterestRelation> list = this.results;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<SortType> list2 = this.sorts;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "CustomerInterestsSearchPage(pagination=" + this.pagination + ", results=" + this.results + ", sorts=" + this.sorts + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Pagination pagination = this.pagination;
        if (pagination == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pagination.writeToParcel(dest, flags);
        }
        List<ProductInterestRelation> list = this.results;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ProductInterestRelation> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<SortType> list2 = this.sorts;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<SortType> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }
}
