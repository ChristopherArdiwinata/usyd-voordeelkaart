package com.ovolab.asw.consumer2.network.extension.wishlist;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.wishlist.WishListEntry;
import com.ovolab.asw.consumer2.network.model.wishlist.Wishlist;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: WishlistExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"totalValue", "", "Lcom/ovolab/asw/consumer2/network/model/wishlist/Wishlist;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class WishlistExtKt {
    public static final double totalValue(Wishlist wishlist) {
        Price price;
        Double value;
        s.i(wishlist, "<this>");
        List<WishListEntry> entries = wishlist.getEntries();
        if (entries == null) {
            return 0.0d;
        }
        Iterator<T> it = entries.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            Product product = ((WishListEntry) it.next()).getProduct();
            dDoubleValue += (product == null || (price = product.getPrice()) == null || (value = price.getValue()) == null) ? 0.0d : value.doubleValue();
        }
        return dDoubleValue;
    }
}
