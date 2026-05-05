package com.ovolab.asw.consumer2.network.extension.order;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderEntryExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isFreeProduct", "", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OrderEntryExtKt {
    public static final boolean isFreeProduct(OrderEntry orderEntry) {
        s.i(orderEntry, "<this>");
        Boolean boolIsGwp = orderEntry.isGwp();
        Boolean bool = Boolean.TRUE;
        return s.e(boolIsGwp, bool) || s.e(orderEntry.getGiveAway(), bool) || s.e(orderEntry.getFreeSample(), bool);
    }
}
