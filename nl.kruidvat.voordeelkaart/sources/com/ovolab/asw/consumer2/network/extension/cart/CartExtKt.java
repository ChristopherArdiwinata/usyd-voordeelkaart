package com.ovolab.asw.consumer2.network.extension.cart;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CartExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0007"}, d2 = {"getProductEntry", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "product", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "containsProduct", "", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CartExtKt {
    public static final boolean containsProduct(Cart cart, Product product) {
        s.i(cart, "<this>");
        OrderEntry productEntry = getProductEntry(cart, product);
        Integer quantity = productEntry != null ? productEntry.getQuantity() : null;
        return (productEntry == null || quantity == null || quantity.intValue() <= 0) ? false : true;
    }

    public static final OrderEntry getProductEntry(Cart cart, Product product) {
        String code;
        List<OrderEntry> entries;
        s.i(cart, "<this>");
        Object obj = null;
        if (product == null || (code = product.getCode()) == null || (entries = cart.getEntries()) == null) {
            return null;
        }
        Iterator<T> it = entries.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Product product2 = ((OrderEntry) next).getProduct();
            if (s.e(code, product2 != null ? product2.getCode() : null)) {
                obj = next;
                break;
            }
        }
        return (OrderEntry) obj;
    }
}
