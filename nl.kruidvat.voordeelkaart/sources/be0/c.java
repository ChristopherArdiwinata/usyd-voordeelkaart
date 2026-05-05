package be0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsTab;
import com.ovolab.asw.consumer2.network.model.promotion.CategoryPromotions;
import com.ovolab.asw.consumer2.network.model.promotion.PromotionTile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: CategoryPromotionsTabUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsTab;", "", "uid", "", "tilesNumber", "Lbe0/b;", "a", "(Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsTab;Ljava/lang/String;I)Lbe0/b;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final CategoryPromotionsTabUiModel a(CategoriesPromotionsTab categoriesPromotionsTab, String str, int i11) {
        s.i(categoriesPromotionsTab, "<this>");
        String localizedUrlLink = categoriesPromotionsTab.getLocalizedUrlLink();
        ArrayList arrayList = null;
        String strP = localizedUrlLink != null ? r.P(localizedUrlLink, "/", "", false, 4, null) : null;
        if (strP == null) {
            strP = "";
        }
        String title = categoriesPromotionsTab.getTitle();
        String str2 = title != null ? title : "";
        List<CategoryPromotions> categories = categoriesPromotionsTab.getCategories();
        if (categories != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = categories.iterator();
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                List<PromotionTile> promotionTiles = ((CategoryPromotions) next).getPromotionTiles();
                if (promotionTiles != null && !promotionTiles.isEmpty()) {
                    z11 = false;
                }
                if (!z11) {
                    arrayList2.add(next);
                }
            }
            if (str != null && str.length() != 0) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (s.e(((CategoryPromotions) obj).getUid(), str)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList2 = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList(u.y(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(e.c((CategoryPromotions) it2.next(), null, i11, 1, null));
            }
            arrayList = arrayList4;
        }
        return new CategoryPromotionsTabUiModel(strP, str2, arrayList);
    }

    public static /* synthetic */ CategoryPromotionsTabUiModel b(CategoriesPromotionsTab categoriesPromotionsTab, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = null;
        }
        if ((i12 & 2) != 0) {
            i11 = 10;
        }
        return a(categoriesPromotionsTab, str, i11);
    }
}
