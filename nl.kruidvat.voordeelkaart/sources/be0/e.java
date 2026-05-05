package be0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: CategoryPromotionsUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\n\u001a\u00020\t*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "uid", "Lbe0/a;", "a", "(Ljava/lang/String;)Lbe0/a;", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;", "image", "", "tilesNumber", "Lbe0/d;", "b", "(Lcom/ovolab/asw/consumer2/network/model/promotion/CategoryPromotions;Ljava/lang/String;I)Lbe0/d;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final a a(String str) {
        KVApp.Companion companion = KVApp.INSTANCE;
        String str2 = (String) companion.get().E(aa0.a.PTLPFreeShippingCategoryUid);
        String str3 = (String) companion.get().E(aa0.a.PTLPDayAndWeekendPromotionsCategoryUid);
        String str4 = (String) companion.get().E(aa0.a.PTLPOnlyInStoreCategoryUid);
        if (s.e(str, str2)) {
            return a.FREESHIPPING;
        }
        if (s.e(str, str3)) {
            return a.DAYANDWEEKENDPROMOTIONS;
        }
        if (s.e(str, str4)) {
            return a.ONLYINSTORE;
        }
        return null;
    }

    public static final CategoryPromotionsUiModel b(CategoryPromotions categoryPromotions, String str, int i11) {
        s.i(categoryPromotions, "<this>");
        List<PromotionTile> promotionTiles = categoryPromotions.getPromotionTiles();
        return new CategoryPromotionsUiModel(CategoryPromotions.copy$default(categoryPromotions, null, null, promotionTiles != null ? u.b1(promotionTiles, i11) : null, 3, null), str, a(categoryPromotions.getUid()));
    }

    public static /* synthetic */ CategoryPromotionsUiModel c(CategoryPromotions categoryPromotions, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = null;
        }
        if ((i12 & 2) != 0) {
            i11 = 20;
        }
        return b(categoryPromotions, str, i11);
    }
}
