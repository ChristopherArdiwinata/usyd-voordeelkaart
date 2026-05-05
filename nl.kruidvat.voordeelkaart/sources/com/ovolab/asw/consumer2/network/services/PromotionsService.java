package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.Promotion;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.promotion.CategoriesPromotionsResponse;
import gk0.y;
import java.util.List;
import jk0.f;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PromotionsService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J>\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H§@¢\u0006\u0004\b\t\u0010\nJ&\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u0002H§@¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000b0\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\b\b\u0001\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/PromotionsService;", "", "", "tabComponentContainerUid", "tabLink", "categoryContainerUid", "fields", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/promotion/CategoriesPromotionsResponse;", "getCategoriesPromotions", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "getGWPPromotions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "brandCode", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getBrandGWPPromotions", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promoCategoryId", "getPromotionDetails", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface PromotionsService {
    @f("promotions/gwp")
    Object getBrandGWPPromotions(@t("masterBrandCode") String str, @t("fields") String str2, Continuation<? super y<List<TopPromotion>>> continuation);

    @f("promotionTiles/{tabComponentContainerUid}/{tabLink}")
    Object getCategoriesPromotions(@s("tabComponentContainerUid") String str, @s("tabLink") String str2, @t("categoryContainerUid") String str3, @t("fields") String str4, Continuation<? super y<CategoriesPromotionsResponse>> continuation);

    @f("promotions/gwp")
    Object getGWPPromotions(@t("fields") String str, Continuation<? super y<List<Promotion>>> continuation);

    @f("promotions/details/{promoCategoryId}")
    Object getPromotionDetails(@s("promoCategoryId") String str, @t("fields") String str2, Continuation<? super y<TopPromotion>> continuation);
}
