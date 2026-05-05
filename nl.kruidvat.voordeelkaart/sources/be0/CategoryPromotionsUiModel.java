package be0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: be0.d, reason: from toString */
/* JADX INFO: compiled from: CategoryPromotionsUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lbe0/d;", "", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "category", "", "imageUrl", "Lbe0/a;", "imageLocalAsset", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;Ljava/lang/String;Lbe0/a;)V", "a", "(Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;Ljava/lang/String;Lbe0/a;)Lbe0/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "c", "()Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "b", "Ljava/lang/String;", "e", "Lbe0/a;", "d", "()Lbe0/a;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CategoryPromotionsUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CategoryPromotions category;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String imageUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final a imageLocalAsset;

    public CategoryPromotionsUiModel(CategoryPromotions category, String str, a aVar) {
        s.i(category, "category");
        this.category = category;
        this.imageUrl = str;
        this.imageLocalAsset = aVar;
    }

    public static /* synthetic */ CategoryPromotionsUiModel b(CategoryPromotionsUiModel categoryPromotionsUiModel, CategoryPromotions categoryPromotions, String str, a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            categoryPromotions = categoryPromotionsUiModel.category;
        }
        if ((i11 & 2) != 0) {
            str = categoryPromotionsUiModel.imageUrl;
        }
        if ((i11 & 4) != 0) {
            aVar = categoryPromotionsUiModel.imageLocalAsset;
        }
        return categoryPromotionsUiModel.a(categoryPromotions, str, aVar);
    }

    public final CategoryPromotionsUiModel a(CategoryPromotions category, String imageUrl, a imageLocalAsset) {
        s.i(category, "category");
        return new CategoryPromotionsUiModel(category, imageUrl, imageLocalAsset);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CategoryPromotions getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getImageLocalAsset() {
        return this.imageLocalAsset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryPromotionsUiModel)) {
            return false;
        }
        CategoryPromotionsUiModel categoryPromotionsUiModel = (CategoryPromotionsUiModel) other;
        return s.e(this.category, categoryPromotionsUiModel.category) && s.e(this.imageUrl, categoryPromotionsUiModel.imageUrl) && this.imageLocalAsset == categoryPromotionsUiModel.imageLocalAsset;
    }

    public int hashCode() {
        int iHashCode = this.category.hashCode() * 31;
        String str = this.imageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        a aVar = this.imageLocalAsset;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "CategoryPromotionsUiModel(category=" + this.category + ", imageUrl=" + this.imageUrl + ", imageLocalAsset=" + this.imageLocalAsset + ")";
    }
}
