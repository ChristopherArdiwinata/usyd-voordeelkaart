package na0;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.SortType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nl.kruidvat.customer.model.PLPType;

/* JADX INFO: renamed from: na0.d0, reason: from toString */
/* JADX INFO: compiled from: ProductsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J@\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0010J\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lna0/d0;", "Landroid/os/Parcelable;", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "", "categoryCode", "query", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "sorting", "<init>", "(Lnl/kruidvat/customer/model/PLPType;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/SortType;)V", "", "s", "()Z", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "(Lnl/kruidvat/customer/model/PLPType;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/SortType;)Lna0/d0;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lnl/kruidvat/customer/model/PLPType;", "g", "()Lnl/kruidvat/customer/model/PLPType;", "b", "Ljava/lang/String;", "f", "c", "i", "d", "Lcom/ovolab/asw/consumer2/network/model/SortType;", "k", "()Lcom/ovolab/asw/consumer2/network/model/SortType;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SearchParams implements Parcelable {
    public static final Parcelable.Creator<SearchParams> CREATOR = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f51678e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final PLPType plpType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String categoryCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String query;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final SortType sorting;

    /* JADX INFO: renamed from: na0.d0$a */
    /* JADX INFO: compiled from: ProductsRepository.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<SearchParams> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SearchParams createFromParcel(Parcel parcel) {
            kotlin.jvm.internal.s.i(parcel, "parcel");
            return new SearchParams(parcel.readInt() == 0 ? null : PLPType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), (SortType) parcel.readParcelable(SearchParams.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SearchParams[] newArray(int i11) {
            return new SearchParams[i11];
        }
    }

    public SearchParams() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ SearchParams e(SearchParams searchParams, PLPType pLPType, String str, String str2, SortType sortType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pLPType = searchParams.plpType;
        }
        if ((i11 & 2) != 0) {
            str = searchParams.categoryCode;
        }
        if ((i11 & 4) != 0) {
            str2 = searchParams.query;
        }
        if ((i11 & 8) != 0) {
            sortType = searchParams.sorting;
        }
        return searchParams.a(pLPType, str, str2, sortType);
    }

    public final SearchParams a(PLPType plpType, String categoryCode, String query, SortType sorting) {
        return new SearchParams(plpType, categoryCode, query, sorting);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchParams)) {
            return false;
        }
        SearchParams searchParams = (SearchParams) other;
        return this.plpType == searchParams.plpType && kotlin.jvm.internal.s.e(this.categoryCode, searchParams.categoryCode) && kotlin.jvm.internal.s.e(this.query, searchParams.query) && kotlin.jvm.internal.s.e(this.sorting, searchParams.sorting);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCategoryCode() {
        return this.categoryCode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PLPType getPlpType() {
        return this.plpType;
    }

    public int hashCode() {
        PLPType pLPType = this.plpType;
        int iHashCode = (pLPType == null ? 0 : pLPType.hashCode()) * 31;
        String str = this.categoryCode;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.query;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SortType sortType = this.sorting;
        return iHashCode3 + (sortType != null ? sortType.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final SortType getSorting() {
        return this.sorting;
    }

    public final boolean s() {
        String str = this.query;
        if (str != null && !x60.r.q0(str)) {
            return true;
        }
        String str2 = this.categoryCode;
        return (str2 == null || x60.r.q0(str2)) ? false : true;
    }

    public String toString() {
        return "SearchParams(plpType=" + this.plpType + ", categoryCode=" + this.categoryCode + ", query=" + this.query + ", sorting=" + this.sorting + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        kotlin.jvm.internal.s.i(dest, "dest");
        PLPType pLPType = this.plpType;
        if (pLPType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pLPType.writeToParcel(dest, flags);
        }
        dest.writeString(this.categoryCode);
        dest.writeString(this.query);
        dest.writeParcelable(this.sorting, flags);
    }

    public SearchParams(PLPType pLPType, String str, String str2, SortType sortType) {
        this.plpType = pLPType;
        this.categoryCode = str;
        this.query = str2;
        this.sorting = sortType;
    }

    public /* synthetic */ SearchParams(PLPType pLPType, String str, String str2, SortType sortType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : pLPType, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : sortType);
    }
}
