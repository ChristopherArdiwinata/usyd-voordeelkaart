package uz;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.PromotionReward;
import com.ovolab.asw.consumer2.network.model.product.RewardType;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfUIReward.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "Luz/b;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;)Luz/b;", "core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final GandalfUIReward a(PromotionReward promotionReward) {
        s.i(promotionReward, "<this>");
        String formattedRewardValue = promotionReward.getFormattedRewardValue();
        String customizedRewardValue = promotionReward.getCustomizedRewardValue();
        RewardType rewardType = promotionReward.getRewardType();
        return new GandalfUIReward(formattedRewardValue, customizedRewardValue, rewardType != null ? e.b(rewardType) : null, promotionReward.getRewardUrl(), promotionReward.getPromoAmount());
    }
}
