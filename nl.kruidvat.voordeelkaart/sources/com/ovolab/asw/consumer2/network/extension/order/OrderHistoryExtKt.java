package com.ovolab.asw.consumer2.network.extension.order;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.OrderHistory;
import com.ovolab.asw.consumer2.network.network.controller.ProductController;
import gk0.y;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderHistoryExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/OrderHistory;", "", "getTotalItem", "(Lgk0/y;)Ljava/lang/Integer;", "network_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class OrderHistoryExtKt {
    public static final Integer getTotalItem(y<OrderHistory> yVar) {
        s.i(yVar, "<this>");
        String strB = yVar.f().b(ProductController.X_TOTAL_COUNT_HEADER);
        if (strB != null) {
            return Integer.valueOf(Integer.parseInt(strB));
        }
        return null;
    }
}
