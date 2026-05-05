package na0;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: na0.z, reason: from toString */
/* JADX INFO: compiled from: NotifyProductsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0006\u0010\u0018¨\u0006\u0019"}, d2 = {"Lna0/z;", "", "", "", "productInterestCodes", "", "isInProgress", "<init>", "(Ljava/util/List;Z)V", "a", "(Ljava/util/List;Z)Lna0/z;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductInterestsState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> productInterestCodes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isInProgress;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductInterestsState() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductInterestsState b(ProductInterestsState productInterestsState, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = productInterestsState.productInterestCodes;
        }
        if ((i11 & 2) != 0) {
            z11 = productInterestsState.isInProgress;
        }
        return productInterestsState.a(list, z11);
    }

    public final ProductInterestsState a(List<String> productInterestCodes, boolean isInProgress) {
        kotlin.jvm.internal.s.i(productInterestCodes, "productInterestCodes");
        return new ProductInterestsState(productInterestCodes, isInProgress);
    }

    public final List<String> c() {
        return this.productInterestCodes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductInterestsState)) {
            return false;
        }
        ProductInterestsState productInterestsState = (ProductInterestsState) other;
        return kotlin.jvm.internal.s.e(this.productInterestCodes, productInterestsState.productInterestCodes) && this.isInProgress == productInterestsState.isInProgress;
    }

    public int hashCode() {
        return (this.productInterestCodes.hashCode() * 31) + Boolean.hashCode(this.isInProgress);
    }

    public String toString() {
        return "ProductInterestsState(productInterestCodes=" + this.productInterestCodes + ", isInProgress=" + this.isInProgress + ")";
    }

    public ProductInterestsState(List<String> productInterestCodes, boolean z11) {
        kotlin.jvm.internal.s.i(productInterestCodes, "productInterestCodes");
        this.productInterestCodes = productInterestCodes;
        this.isInProgress = z11;
    }

    public /* synthetic */ ProductInterestsState(List list, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? kotlin.collections.u.n() : list, (i11 & 2) != 0 ? false : z11);
    }
}
