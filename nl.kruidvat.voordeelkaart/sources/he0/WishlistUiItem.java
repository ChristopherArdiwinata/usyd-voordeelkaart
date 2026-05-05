package he0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import ie0.ProductUiState;
import kotlin.Metadata;

/* JADX INFO: renamed from: he0.m0, reason: from toString */
/* JADX INFO: compiled from: WishlistViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lhe0/m0;", "", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "wishlistEntry", "Lie0/e0;", "productUiState", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;Lie0/e0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "b", "()Lcom/ovolab/asw/consumer2/network/model/wishlist/WishListEntry;", "Lie0/e0;", "()Lie0/e0;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishlistUiItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final WishListEntry wishlistEntry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final ProductUiState productUiState;

    public WishlistUiItem(WishListEntry wishlistEntry, ProductUiState productUiState) {
        kotlin.jvm.internal.s.i(wishlistEntry, "wishlistEntry");
        kotlin.jvm.internal.s.i(productUiState, "productUiState");
        this.wishlistEntry = wishlistEntry;
        this.productUiState = productUiState;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ProductUiState getProductUiState() {
        return this.productUiState;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final WishListEntry getWishlistEntry() {
        return this.wishlistEntry;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistUiItem)) {
            return false;
        }
        WishlistUiItem wishlistUiItem = (WishlistUiItem) other;
        return kotlin.jvm.internal.s.e(this.wishlistEntry, wishlistUiItem.wishlistEntry) && kotlin.jvm.internal.s.e(this.productUiState, wishlistUiItem.productUiState);
    }

    public int hashCode() {
        return (this.wishlistEntry.hashCode() * 31) + this.productUiState.hashCode();
    }

    public String toString() {
        return "WishlistUiItem(wishlistEntry=" + this.wishlistEntry + ", productUiState=" + this.productUiState + ")";
    }
}
