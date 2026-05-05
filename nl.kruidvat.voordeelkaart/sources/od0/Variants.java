package od0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.List;
import kotlin.EnumC1438s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: od0.k6, reason: from toString */
/* JADX INFO: compiled from: ProductDetailViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lod0/k6;", "", "", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "colorVariants", "sizeVariants", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lca0/s;", "variantType", "c", "(Lca0/s;)Ljava/util/List;", "a", "(Ljava/util/List;Ljava/util/List;)Lod0/k6;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Variants {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Product> colorVariants;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Product> sizeVariants;

    /* JADX INFO: renamed from: od0.k6$a */
    /* JADX INFO: compiled from: ProductDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57511a;

        static {
            int[] iArr = new int[EnumC1438s.values().length];
            try {
                iArr[EnumC1438s.Size.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1438s.Color.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57511a = iArr;
        }
    }

    public Variants(List<Product> colorVariants, List<Product> sizeVariants) {
        kotlin.jvm.internal.s.i(colorVariants, "colorVariants");
        kotlin.jvm.internal.s.i(sizeVariants, "sizeVariants");
        this.colorVariants = colorVariants;
        this.sizeVariants = sizeVariants;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Variants b(Variants variants, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = variants.colorVariants;
        }
        if ((i11 & 2) != 0) {
            list2 = variants.sizeVariants;
        }
        return variants.a(list, list2);
    }

    public final Variants a(List<Product> colorVariants, List<Product> sizeVariants) {
        kotlin.jvm.internal.s.i(colorVariants, "colorVariants");
        kotlin.jvm.internal.s.i(sizeVariants, "sizeVariants");
        return new Variants(colorVariants, sizeVariants);
    }

    public final List<Product> c(EnumC1438s variantType) {
        kotlin.jvm.internal.s.i(variantType, "variantType");
        int i11 = a.f57511a[variantType.ordinal()];
        if (i11 == 1) {
            return this.sizeVariants;
        }
        if (i11 == 2) {
            return this.colorVariants;
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Variants)) {
            return false;
        }
        Variants variants = (Variants) other;
        return kotlin.jvm.internal.s.e(this.colorVariants, variants.colorVariants) && kotlin.jvm.internal.s.e(this.sizeVariants, variants.sizeVariants);
    }

    public int hashCode() {
        return (this.colorVariants.hashCode() * 31) + this.sizeVariants.hashCode();
    }

    public String toString() {
        return "Variants(colorVariants=" + this.colorVariants + ", sizeVariants=" + this.sizeVariants + ")";
    }

    public /* synthetic */ Variants(List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? kotlin.collections.u.n() : list, (i11 & 2) != 0 ? kotlin.collections.u.n() : list2);
    }
}
