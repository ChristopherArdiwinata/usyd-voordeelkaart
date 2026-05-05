package hd0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.order.payment.PayWithPointsEntry;
import com.ovolab.asw.consumer2.network.model.order.payment.PayWithPointsPaymentMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PayWithPointsUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsPaymentMode;", "Lhd0/a;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsPaymentMode;)Lhd0/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final PayWithPointsUiModel a(PayWithPointsPaymentMode payWithPointsPaymentMode) {
        s.i(payWithPointsPaymentMode, "<this>");
        Boolean active = payWithPointsPaymentMode.getActive();
        boolean zBooleanValue = active != null ? active.booleanValue() : false;
        List<PayWithPointsEntry> entries = payWithPointsPaymentMode.getEntries();
        if (entries == null) {
            entries = u.n();
        }
        return new PayWithPointsUiModel(zBooleanValue, (PayWithPointsEntry) u.u0(entries));
    }
}
