package sb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryPromise;
import ib0.KVCartUiModel;
import ib0.KVOnlineOrderEntryUiModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: CheckoutMissingPromotionExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lsb0/c7;", "Lib0/j;", "entry", "", "a", "(Lsb0/c7;Lib0/j;)Z", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j3 {
    public static final boolean a(MissingOffersUiState missingOffersUiState, KVOnlineOrderEntryUiModel entry) {
        Cart cart;
        DeliveryPromise deliveryPromise;
        kotlin.jvm.internal.s.i(missingOffersUiState, "<this>");
        kotlin.jvm.internal.s.i(entry, "entry");
        KVCartUiModel cartState = missingOffersUiState.getCartState();
        return kotlin.jvm.internal.s.e((cartState == null || (cart = cartState.getCart()) == null || (deliveryPromise = cart.getDeliveryPromise()) == null) ? null : deliveryPromise.getCode(), "CCT") && entry.k(true) <= entry.getQuantity();
    }
}
