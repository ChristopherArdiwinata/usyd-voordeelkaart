package uz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import com.ovolab.asw.consumer2.network.model.product.PromotionReward;
import com.ovolab.asw.consumer2.network.model.product.PromotionType;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUITopPromotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "Luz/f;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;)Luz/f;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final GandalfUITopPromotion a(TopPromotion topPromotion) {
        s.i(topPromotion, "<this>");
        PromotionType promotionType = topPromotion.getPromotionType();
        a aVarA = promotionType != null ? e.a(promotionType) : null;
        PromotionReward reward = topPromotion.getReward();
        GandalfUIReward gandalfUIRewardA = reward != null ? c.a(reward) : null;
        String startDate = topPromotion.getStartDate();
        String endDate = topPromotion.getEndDate();
        String longDescription = topPromotion.getLongDescription();
        ProductBadge badge = topPromotion.getBadge();
        tz.e eVarA = badge != null ? tz.f.a(badge) : null;
        Price multiRewardValue = topPromotion.getMultiRewardValue();
        String formattedValue = multiRewardValue != null ? multiRewardValue.getFormattedValue() : null;
        Price minimumPurchaseAmount = topPromotion.getMinimumPurchaseAmount();
        return new GandalfUITopPromotion(aVarA, gandalfUIRewardA, startDate, endDate, longDescription, eVarA, formattedValue, minimumPurchaseAmount != null ? minimumPurchaseAmount.getFormattedValue() : null);
    }
}
