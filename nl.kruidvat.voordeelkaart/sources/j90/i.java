package j90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;

/* JADX INFO: compiled from: FirebaseCheckoutStartedEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lj90/i;", "Lf90/a;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "", "swipeToBuy", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Z)V", "", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "c", "Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Cart cart;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean swipeToBuy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Cart cart, boolean z11) {
        super("begin_checkout");
        kotlin.jvm.internal.s.i(cart, "cart");
        this.cart = cart;
        this.swipeToBuy = z11;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        Double value;
        Map<String, g80.a> mapW = r0.w(f90.b.g(this.cart));
        g80.b.a(mapW, "swipe_to_buy", Boolean.valueOf(this.swipeToBuy));
        g80.b.d(mapW, "cart_quantity", Long.valueOf(f90.b.j(this.cart)));
        Price totalPrice = this.cart.getTotalPrice();
        g80.b.b(mapW, "value", totalPrice != null ? totalPrice.getValue() : null);
        Price totalDiscounts = this.cart.getTotalDiscounts();
        g80.b.b(mapW, "cart_discount", totalDiscounts != null ? totalDiscounts.getValue() : null);
        Price appliedVouchersAmount = this.cart.getAppliedVouchersAmount();
        g80.b.b(mapW, "coupon_amount", appliedVouchersAmount != null ? appliedVouchersAmount.getValue() : null);
        g80.b.e(mapW, "coupon", f90.b.a(this.cart.getAppliedVouchers()));
        Price totalPrice2 = this.cart.getTotalPrice();
        g80.b.e(mapW, "currency", totalPrice2 != null ? totalPrice2.getCurrencyIso() : null);
        g80.b.d(mapW, "loyalty_value", Long.valueOf(this.cart.getRedeemLoyaltyPoints() != null ? r1.intValue() : 0L));
        List<GiftCardTransaction> giftCardTransactions = this.cart.getGiftCardTransactions();
        double d11 = 0.0d;
        if (giftCardTransactions != null) {
            Iterator<T> it = giftCardTransactions.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                Price appliedAmount = ((GiftCardTransaction) it.next()).getAppliedAmount();
                dDoubleValue += (appliedAmount == null || (value = appliedAmount.getValue()) == null) ? 0.0d : value.doubleValue();
            }
            d11 = dDoubleValue;
        }
        g80.b.b(mapW, "gift_card_value", Double.valueOf(d11));
        return mapW;
    }
}
