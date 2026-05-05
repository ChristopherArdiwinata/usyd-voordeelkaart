package od0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: od0.h6, reason: from toString */
/* JADX INFO: compiled from: ProductDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ8\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lod0/h6;", "", "Lod0/j6;", "sizeVariantState", "colorVariantState", "Lod0/k6;", "variants", "", "timestamp", "<init>", "(Lod0/j6;Lod0/j6;Lod0/k6;J)V", "a", "(Lod0/j6;Lod0/j6;Lod0/k6;J)Lod0/h6;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lod0/j6;", "d", "()Lod0/j6;", "b", "c", "Lod0/k6;", "e", "()Lod0/k6;", "J", "getTimestamp", "()J", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ProductVariantsUIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final VariantState sizeVariantState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final VariantState colorVariantState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Variants variants;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public ProductVariantsUIState() {
        this(null, null, null, 0L, 15, null);
    }

    public static /* synthetic */ ProductVariantsUIState b(ProductVariantsUIState productVariantsUIState, VariantState variantState, VariantState variantState2, Variants variants, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            variantState = productVariantsUIState.sizeVariantState;
        }
        if ((i11 & 2) != 0) {
            variantState2 = productVariantsUIState.colorVariantState;
        }
        if ((i11 & 4) != 0) {
            variants = productVariantsUIState.variants;
        }
        if ((i11 & 8) != 0) {
            j11 = productVariantsUIState.timestamp;
        }
        Variants variants2 = variants;
        return productVariantsUIState.a(variantState, variantState2, variants2, j11);
    }

    public final ProductVariantsUIState a(VariantState sizeVariantState, VariantState colorVariantState, Variants variants, long timestamp) {
        kotlin.jvm.internal.s.i(sizeVariantState, "sizeVariantState");
        kotlin.jvm.internal.s.i(colorVariantState, "colorVariantState");
        kotlin.jvm.internal.s.i(variants, "variants");
        return new ProductVariantsUIState(sizeVariantState, colorVariantState, variants, timestamp);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final VariantState getColorVariantState() {
        return this.colorVariantState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final VariantState getSizeVariantState() {
        return this.sizeVariantState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Variants getVariants() {
        return this.variants;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductVariantsUIState)) {
            return false;
        }
        ProductVariantsUIState productVariantsUIState = (ProductVariantsUIState) other;
        return kotlin.jvm.internal.s.e(this.sizeVariantState, productVariantsUIState.sizeVariantState) && kotlin.jvm.internal.s.e(this.colorVariantState, productVariantsUIState.colorVariantState) && kotlin.jvm.internal.s.e(this.variants, productVariantsUIState.variants) && this.timestamp == productVariantsUIState.timestamp;
    }

    public int hashCode() {
        return (((((this.sizeVariantState.hashCode() * 31) + this.colorVariantState.hashCode()) * 31) + this.variants.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "ProductVariantsUIState(sizeVariantState=" + this.sizeVariantState + ", colorVariantState=" + this.colorVariantState + ", variants=" + this.variants + ", timestamp=" + this.timestamp + ")";
    }

    public ProductVariantsUIState(VariantState sizeVariantState, VariantState colorVariantState, Variants variants, long j11) {
        kotlin.jvm.internal.s.i(sizeVariantState, "sizeVariantState");
        kotlin.jvm.internal.s.i(colorVariantState, "colorVariantState");
        kotlin.jvm.internal.s.i(variants, "variants");
        this.sizeVariantState = sizeVariantState;
        this.colorVariantState = colorVariantState;
        this.variants = variants;
        this.timestamp = j11;
    }

    public /* synthetic */ ProductVariantsUIState(VariantState variantState, VariantState variantState2, Variants variants, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new VariantState(null, null, null, false, 15, null) : variantState, (i11 & 2) != 0 ? new VariantState(null, null, null, false, 15, null) : variantState2, (i11 & 4) != 0 ? new Variants(null, null, 3, null) : variants, (i11 & 8) != 0 ? System.currentTimeMillis() : j11);
    }
}
