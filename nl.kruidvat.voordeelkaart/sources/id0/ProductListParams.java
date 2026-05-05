package id0;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.navigation.NavigationCategoryHierarchy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nl.kruidvat.customer.model.PLPType;

/* JADX INFO: renamed from: id0.r0, reason: from toString */
/* JADX INFO: compiled from: ProductListParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019Jv\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010!\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b.\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\b1\u0010\u001dR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b7\u0010\u001d¨\u00068"}, d2 = {"Lid0/r0;", "Landroid/os/Parcelable;", "Lnl/kruidvat/customer/model/PLPType;", "plpType", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "category", "", "brandCode", "promoCode", "searchTerm", "query", "", "isModal", "showSearchBar", "sort", "<init>", "(Lnl/kruidvat/customer/model/PLPType;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "(Lnl/kruidvat/customer/model/PLPType;Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)Lid0/r0;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lnl/kruidvat/customer/model/PLPType;", "i", "()Lnl/kruidvat/customer/model/PLPType;", "b", "Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "g", "()Lcom/ovolab/asw/consumer2/network/model/navigation/NavigationCategoryHierarchy;", "c", "Ljava/lang/String;", "f", "d", "k", "e", "u", "s", "Z", "z", "()Z", "h", "w", "y", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductListParams implements Parcelable {
    public static final Parcelable.Creator<ProductListParams> CREATOR = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f37881j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final PLPType plpType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final NavigationCategoryHierarchy category;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String brandCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String promoCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String searchTerm;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String query;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isModal;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showSearchBar;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final String sort;

    /* JADX INFO: renamed from: id0.r0$a */
    /* JADX INFO: compiled from: ProductListParams.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<ProductListParams> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ProductListParams createFromParcel(Parcel parcel) {
            boolean z11;
            kotlin.jvm.internal.s.i(parcel, "parcel");
            PLPType pLPTypeCreateFromParcel = PLPType.CREATOR.createFromParcel(parcel);
            NavigationCategoryHierarchy navigationCategoryHierarchy = (NavigationCategoryHierarchy) parcel.readParcelable(ProductListParams.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z12 = false;
            if (parcel.readInt() != 0) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
            }
            return new ProductListParams(pLPTypeCreateFromParcel, navigationCategoryHierarchy, string, string2, string3, string4, z12, parcel.readInt() == 0 ? z11 : true, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ProductListParams[] newArray(int i11) {
            return new ProductListParams[i11];
        }
    }

    public ProductListParams(PLPType plpType, NavigationCategoryHierarchy navigationCategoryHierarchy, String str, String str2, String str3, String str4, boolean z11, boolean z12, String str5) {
        kotlin.jvm.internal.s.i(plpType, "plpType");
        this.plpType = plpType;
        this.category = navigationCategoryHierarchy;
        this.brandCode = str;
        this.promoCode = str2;
        this.searchTerm = str3;
        this.query = str4;
        this.isModal = z11;
        this.showSearchBar = z12;
        this.sort = str5;
    }

    public static /* synthetic */ ProductListParams e(ProductListParams productListParams, PLPType pLPType, NavigationCategoryHierarchy navigationCategoryHierarchy, String str, String str2, String str3, String str4, boolean z11, boolean z12, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            pLPType = productListParams.plpType;
        }
        if ((i11 & 2) != 0) {
            navigationCategoryHierarchy = productListParams.category;
        }
        if ((i11 & 4) != 0) {
            str = productListParams.brandCode;
        }
        if ((i11 & 8) != 0) {
            str2 = productListParams.promoCode;
        }
        if ((i11 & 16) != 0) {
            str3 = productListParams.searchTerm;
        }
        if ((i11 & 32) != 0) {
            str4 = productListParams.query;
        }
        if ((i11 & 64) != 0) {
            z11 = productListParams.isModal;
        }
        if ((i11 & 128) != 0) {
            z12 = productListParams.showSearchBar;
        }
        if ((i11 & 256) != 0) {
            str5 = productListParams.sort;
        }
        boolean z13 = z12;
        String str6 = str5;
        String str7 = str4;
        boolean z14 = z11;
        String str8 = str3;
        String str9 = str;
        return productListParams.a(pLPType, navigationCategoryHierarchy, str9, str2, str8, str7, z14, z13, str6);
    }

    public final ProductListParams a(PLPType plpType, NavigationCategoryHierarchy category, String brandCode, String promoCode, String searchTerm, String query, boolean isModal, boolean showSearchBar, String sort) {
        kotlin.jvm.internal.s.i(plpType, "plpType");
        return new ProductListParams(plpType, category, brandCode, promoCode, searchTerm, query, isModal, showSearchBar, sort);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductListParams)) {
            return false;
        }
        ProductListParams productListParams = (ProductListParams) other;
        return this.plpType == productListParams.plpType && kotlin.jvm.internal.s.e(this.category, productListParams.category) && kotlin.jvm.internal.s.e(this.brandCode, productListParams.brandCode) && kotlin.jvm.internal.s.e(this.promoCode, productListParams.promoCode) && kotlin.jvm.internal.s.e(this.searchTerm, productListParams.searchTerm) && kotlin.jvm.internal.s.e(this.query, productListParams.query) && this.isModal == productListParams.isModal && this.showSearchBar == productListParams.showSearchBar && kotlin.jvm.internal.s.e(this.sort, productListParams.sort);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getBrandCode() {
        return this.brandCode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final NavigationCategoryHierarchy getCategory() {
        return this.category;
    }

    public int hashCode() {
        int iHashCode = this.plpType.hashCode() * 31;
        NavigationCategoryHierarchy navigationCategoryHierarchy = this.category;
        int iHashCode2 = (iHashCode + (navigationCategoryHierarchy == null ? 0 : navigationCategoryHierarchy.hashCode())) * 31;
        String str = this.brandCode;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.promoCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.searchTerm;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.query;
        int iHashCode6 = (((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isModal)) * 31) + Boolean.hashCode(this.showSearchBar)) * 31;
        String str5 = this.sort;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final PLPType getPlpType() {
        return this.plpType;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getPromoCode() {
        return this.promoCode;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    public String toString() {
        return "ProductListParams(plpType=" + this.plpType + ", category=" + this.category + ", brandCode=" + this.brandCode + ", promoCode=" + this.promoCode + ", searchTerm=" + this.searchTerm + ", query=" + this.query + ", isModal=" + this.isModal + ", showSearchBar=" + this.showSearchBar + ", sort=" + this.sort + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getSearchTerm() {
        return this.searchTerm;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getShowSearchBar() {
        return this.showSearchBar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        kotlin.jvm.internal.s.i(dest, "dest");
        this.plpType.writeToParcel(dest, flags);
        dest.writeParcelable(this.category, flags);
        dest.writeString(this.brandCode);
        dest.writeString(this.promoCode);
        dest.writeString(this.searchTerm);
        dest.writeString(this.query);
        dest.writeInt(this.isModal ? 1 : 0);
        dest.writeInt(this.showSearchBar ? 1 : 0);
        dest.writeString(this.sort);
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsModal() {
        return this.isModal;
    }

    public /* synthetic */ ProductListParams(PLPType pLPType, NavigationCategoryHierarchy navigationCategoryHierarchy, String str, String str2, String str3, String str4, boolean z11, boolean z12, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(pLPType, (i11 & 2) != 0 ? null : navigationCategoryHierarchy, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? false : z11, (i11 & 128) != 0 ? false : z12, (i11 & 256) != 0 ? null : str5);
    }
}
