package he0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: he0.c, reason: from toString */
/* JADX INFO: compiled from: WishlistViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0012¨\u0006%"}, d2 = {"Lhe0/c;", "", "", "Lhe0/m0;", "items", "", "isAvailable", "isLoading", "", "error", "", "defaultMinCartQuantity", "defaultMaxXCartQuantity", "<init>", "(Ljava/util/List;ZZLjava/lang/String;II)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Z", "()Z", "c", "d", "Ljava/lang/String;", "getError", "e", "I", "getDefaultMinCartQuantity", "f", "getDefaultMaxXCartQuantity", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishListUiState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<WishlistUiItem> items;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isAvailable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String error;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int defaultMinCartQuantity;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final int defaultMaxXCartQuantity;

    public WishListUiState() {
        this(null, false, false, null, 0, 0, 63, null);
    }

    public final List<WishlistUiItem> a() {
        return this.items;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishListUiState)) {
            return false;
        }
        WishListUiState wishListUiState = (WishListUiState) other;
        return kotlin.jvm.internal.s.e(this.items, wishListUiState.items) && this.isAvailable == wishListUiState.isAvailable && this.isLoading == wishListUiState.isLoading && kotlin.jvm.internal.s.e(this.error, wishListUiState.error) && this.defaultMinCartQuantity == wishListUiState.defaultMinCartQuantity && this.defaultMaxXCartQuantity == wishListUiState.defaultMaxXCartQuantity;
    }

    public int hashCode() {
        int iHashCode = ((((this.items.hashCode() * 31) + Boolean.hashCode(this.isAvailable)) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        String str = this.error;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.defaultMinCartQuantity)) * 31) + Integer.hashCode(this.defaultMaxXCartQuantity);
    }

    public String toString() {
        return "WishListUiState(items=" + this.items + ", isAvailable=" + this.isAvailable + ", isLoading=" + this.isLoading + ", error=" + this.error + ", defaultMinCartQuantity=" + this.defaultMinCartQuantity + ", defaultMaxXCartQuantity=" + this.defaultMaxXCartQuantity + ")";
    }

    public WishListUiState(List<WishlistUiItem> items, boolean z11, boolean z12, String str, int i11, int i12) {
        kotlin.jvm.internal.s.i(items, "items");
        this.items = items;
        this.isAvailable = z11;
        this.isLoading = z12;
        this.error = str;
        this.defaultMinCartQuantity = i11;
        this.defaultMaxXCartQuantity = i12;
    }

    public /* synthetic */ WishListUiState(List list, boolean z11, boolean z12, String str, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? kotlin.collections.u.n() : list, (i13 & 2) != 0 ? false : z11, (i13 & 4) != 0 ? false : z12, (i13 & 8) != 0 ? null : str, (i13 & 16) != 0 ? 1 : i11, (i13 & 32) != 0 ? 15 : i12);
    }
}
