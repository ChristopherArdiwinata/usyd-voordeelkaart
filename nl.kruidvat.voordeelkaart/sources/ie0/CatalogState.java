package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ie0.e, reason: from toString */
/* JADX INFO: compiled from: CatalogUseCase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u0005\u0012$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJf\u0010\r\u001a\u00020\u00002$\b\u0002\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00052$\b\u0002\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007`\u00052\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R3\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R3\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007`\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lie0/e;", "", "Ljava/util/HashMap;", "", "Lie0/i;", "Lkotlin/collections/HashMap;", "categories", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "promotions", "", "isLoading", "<init>", "(Ljava/util/HashMap;Ljava/util/HashMap;Z)V", "a", "(Ljava/util/HashMap;Ljava/util/HashMap;Z)Lie0/e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/HashMap;", "c", "()Ljava/util/HashMap;", "b", "d", "Z", "e", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CatalogState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final HashMap<String, CategoryLayer> categories;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final HashMap<String, CategoryPromotions> promotions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    public CatalogState() {
        this(null, null, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CatalogState b(CatalogState catalogState, HashMap map, HashMap map2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = catalogState.categories;
        }
        if ((i11 & 2) != 0) {
            map2 = catalogState.promotions;
        }
        if ((i11 & 4) != 0) {
            z11 = catalogState.isLoading;
        }
        return catalogState.a(map, map2, z11);
    }

    public final CatalogState a(HashMap<String, CategoryLayer> categories, HashMap<String, CategoryPromotions> promotions, boolean isLoading) {
        kotlin.jvm.internal.s.i(categories, "categories");
        kotlin.jvm.internal.s.i(promotions, "promotions");
        return new CatalogState(categories, promotions, isLoading);
    }

    public final HashMap<String, CategoryLayer> c() {
        return this.categories;
    }

    public final HashMap<String, CategoryPromotions> d() {
        return this.promotions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogState)) {
            return false;
        }
        CatalogState catalogState = (CatalogState) other;
        return kotlin.jvm.internal.s.e(this.categories, catalogState.categories) && kotlin.jvm.internal.s.e(this.promotions, catalogState.promotions) && this.isLoading == catalogState.isLoading;
    }

    public int hashCode() {
        return (((this.categories.hashCode() * 31) + this.promotions.hashCode()) * 31) + Boolean.hashCode(this.isLoading);
    }

    public String toString() {
        return "CatalogState(categories=" + this.categories + ", promotions=" + this.promotions + ", isLoading=" + this.isLoading + ")";
    }

    public CatalogState(HashMap<String, CategoryLayer> categories, HashMap<String, CategoryPromotions> promotions, boolean z11) {
        kotlin.jvm.internal.s.i(categories, "categories");
        kotlin.jvm.internal.s.i(promotions, "promotions");
        this.categories = categories;
        this.promotions = promotions;
        this.isLoading = z11;
    }

    public /* synthetic */ CatalogState(HashMap map, HashMap map2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new HashMap() : map, (i11 & 2) != 0 ? new HashMap() : map2, (i11 & 4) != 0 ? false : z11);
    }
}
