package lb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.store.WeekdayOpening;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KVOrderDetailUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Order;", "Llb0/d;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)Llb0/d;", "Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;", "Llb0/k;", "b", "(Lcom/ovolab/asw/consumer2/network/model/store/WeekdayOpening;)Llb0/k;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final KVOrderDetailUiModel a(Order order) {
        s.i(order, "<this>");
        return new KVOrderDetailUiModel(order);
    }

    public static final KVWeekdayOpeningUiModel b(WeekdayOpening weekdayOpening) {
        s.i(weekdayOpening, "<this>");
        return new KVWeekdayOpeningUiModel(weekdayOpening, false, false, 6, null);
    }
}
