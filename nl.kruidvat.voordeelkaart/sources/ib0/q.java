package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.payment.Tax;
import java.text.NumberFormat;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: TaxUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;", "Lib0/p;", "b", "(Lcom/ovolab/asw/consumer2/network/model/order/payment/Tax;)Lib0/p;", "Lcom/ovolab/asw/consumer2/network/model/Price;", "", "a", "(Lcom/ovolab/asw/consumer2/network/model/Price;Lz3/q;I)Ljava/lang/String;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {
    public static final String a(Price price, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(price, "<this>");
        if (C3804c0.m()) {
            C3804c0.q(355241386, i11, -1, "nl.kruidvat.customer.app.ui.cart.model.getPriceWithoutCurrency (TaxUiModel.kt:26)");
        }
        boolean zX = interfaceC3901q.X(price.getValue());
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            numberInstance.setMinimumFractionDigits(2);
            objE = numberInstance.format(price.getValue());
            interfaceC3901q.w(objE);
        }
        String str = (String) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return str;
    }

    public static final TaxUiModel b(Tax tax) {
        s.i(tax, "<this>");
        return new TaxUiModel(tax);
    }
}
