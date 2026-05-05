package lb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Consignment;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KVConsignmentUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Consignment;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "order", "", "deliveryType", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "deliveryOrderGroup", "", "count", "Llb0/b;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/Consignment;Lcom/ovolab/asw/consumer2/network/model/order/Order;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;I)Llb0/b;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    public static final KVConsignmentUiModel a(Consignment consignment, Order order, String str, DeliveryOrderEntryGroup deliveryOrderGroup, int i11) {
        s.i(deliveryOrderGroup, "deliveryOrderGroup");
        return new KVConsignmentUiModel(order, consignment, str, deliveryOrderGroup, i11, null, 32, null);
    }
}
