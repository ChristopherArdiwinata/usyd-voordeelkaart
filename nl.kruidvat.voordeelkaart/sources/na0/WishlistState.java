package na0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: na0.n0, reason: from toString */
/* JADX INFO: compiled from: WishlistRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lna0/n0;", "", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "wishlist", "", "errorMessage", "", "isInProgress", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fieldsRequested", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/services/FieldsRequested;)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/services/FieldsRequested;)Lna0/n0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "d", "()Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "b", "Ljava/lang/String;", "c", "Z", "e", "()Z", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "getFieldsRequested", "()Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class WishlistState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Wishlist wishlist;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final FieldsRequested fieldsRequested;

    public WishlistState() {
        this(null, null, false, null, 15, null);
    }

    public static /* synthetic */ WishlistState b(WishlistState wishlistState, Wishlist wishlist, String str, boolean z11, FieldsRequested fieldsRequested, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            wishlist = wishlistState.wishlist;
        }
        if ((i11 & 2) != 0) {
            str = wishlistState.errorMessage;
        }
        if ((i11 & 4) != 0) {
            z11 = wishlistState.isInProgress;
        }
        if ((i11 & 8) != 0) {
            fieldsRequested = wishlistState.fieldsRequested;
        }
        return wishlistState.a(wishlist, str, z11, fieldsRequested);
    }

    public final WishlistState a(Wishlist wishlist, String errorMessage, boolean isInProgress, FieldsRequested fieldsRequested) {
        kotlin.jvm.internal.s.i(fieldsRequested, "fieldsRequested");
        return new WishlistState(wishlist, errorMessage, isInProgress, fieldsRequested);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Wishlist getWishlist() {
        return this.wishlist;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsInProgress() {
        return this.isInProgress;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WishlistState)) {
            return false;
        }
        WishlistState wishlistState = (WishlistState) other;
        return kotlin.jvm.internal.s.e(this.wishlist, wishlistState.wishlist) && kotlin.jvm.internal.s.e(this.errorMessage, wishlistState.errorMessage) && this.isInProgress == wishlistState.isInProgress && this.fieldsRequested == wishlistState.fieldsRequested;
    }

    public int hashCode() {
        Wishlist wishlist = this.wishlist;
        int iHashCode = (wishlist == null ? 0 : wishlist.hashCode()) * 31;
        String str = this.errorMessage;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isInProgress)) * 31) + this.fieldsRequested.hashCode();
    }

    public String toString() {
        return "WishlistState(wishlist=" + this.wishlist + ", errorMessage=" + this.errorMessage + ", isInProgress=" + this.isInProgress + ", fieldsRequested=" + this.fieldsRequested + ")";
    }

    public WishlistState(Wishlist wishlist, String str, boolean z11, FieldsRequested fieldsRequested) {
        kotlin.jvm.internal.s.i(fieldsRequested, "fieldsRequested");
        this.wishlist = wishlist;
        this.errorMessage = str;
        this.isInProgress = z11;
        this.fieldsRequested = fieldsRequested;
    }

    public /* synthetic */ WishlistState(Wishlist wishlist, String str, boolean z11, FieldsRequested fieldsRequested, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : wishlist, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? FieldsRequested.FULL : fieldsRequested);
    }
}
