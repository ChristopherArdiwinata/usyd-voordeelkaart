package ed0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Order;
import kotlin.Metadata;

/* JADX INFO: compiled from: OrderUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Order;", "Led0/b5;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)Led0/b5;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c5 {
    public static final OrderUiModel a(Order order) {
        kotlin.jvm.internal.s.i(order, "<this>");
        return new OrderUiModel(order);
    }
}
