package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: ib0.a, reason: from toString */
/* JADX INFO: compiled from: CartPromotionUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\b¨\u0006\u0017"}, d2 = {"Lib0/a;", "", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "promotion", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "getPromotion", "()Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "b", "Ljava/lang/String;", "amountFormattedValue", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CartPromotionUiModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final CartPromotion promotion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String amountFormattedValue;

    public CartPromotionUiModel(CartPromotion promotion) {
        Double value;
        s.i(promotion, "promotion");
        this.promotion = promotion;
        Price amount = promotion.getAmount();
        String string = new BigDecimal((amount == null || (value = amount.getValue()) == null) ? 0.0d : value.doubleValue()).setScale(2, RoundingMode.HALF_UP).toString();
        s.h(string, "toString(...)");
        this.amountFormattedValue = string;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAmountFormattedValue() {
        return this.amountFormattedValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CartPromotionUiModel) && s.e(this.promotion, ((CartPromotionUiModel) other).promotion);
    }

    public int hashCode() {
        return this.promotion.hashCode();
    }

    public String toString() {
        return "CartPromotionUiModel(promotion=" + this.promotion + ")";
    }
}
