package lc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.AdditionalDeliveryInfo;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.Status;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import tz.GandalfUIProduct;

/* JADX INFO: compiled from: OrderMappers.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/Order;", "Ltz/c;", "a", "(Lcom/ovolab/asw/consumer2/network/model/order/Order;)Ltz/c;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n3 {
    public static final tz.c a(Order order) {
        GandalfUIProduct gandalfUIProductD;
        kotlin.jvm.internal.s.i(order, "<this>");
        String code = order.getCode();
        String str = code == null ? "" : code;
        boolean z11 = order.getStatus() == Status.COMPLETED;
        Price amountToPay = order.getAmountToPay();
        List listN = null;
        String formattedValue = amountToPay != null ? amountToPay.getFormattedValue() : null;
        String str2 = formattedValue == null ? "" : formattedValue;
        String created = order.getCreated();
        AdditionalDeliveryInfo additionalDeliveryInfo = order.getAdditionalDeliveryInfo();
        String deliveryPromise = additionalDeliveryInfo != null ? additionalDeliveryInfo.getDeliveryPromise() : null;
        List<String> trackingUrls = order.getTrackingUrls();
        String str3 = trackingUrls != null ? (String) kotlin.collections.u.u0(trackingUrls) : null;
        Status status = order.getStatus();
        String strName = status != null ? status.name() : null;
        String statusDisplay = order.getStatusDisplay();
        DeliveryMode deliveryMode = order.getDeliveryMode();
        String code2 = deliveryMode != null ? deliveryMode.getCode() : null;
        List<OrderEntry> entries = order.getEntries();
        if (entries != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = entries.iterator();
            while (it.hasNext()) {
                Product product = ((OrderEntry) it.next()).getProduct();
                String imageUrlPLP = (product == null || (gandalfUIProductD = tz.g.d(product)) == null) ? null : gandalfUIProductD.getImageUrlPLP();
                if (imageUrlPLP != null) {
                    arrayList.add(imageUrlPLP);
                }
            }
            listN = arrayList;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        return new tz.c(str, z11, str2, created, a70.a.d(listN), deliveryPromise, strName, statusDisplay, str3, code2);
    }
}
