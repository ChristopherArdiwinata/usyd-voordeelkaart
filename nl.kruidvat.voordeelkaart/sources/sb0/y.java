package sb0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryModeList;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliverySlot;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1428i;
import kotlin.C1435p;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import sb0.b7;
import sb0.w7;
import yd0.DeliveryPromiseUiModel;

/* JADX INFO: compiled from: CheckoutDeliveryModesUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\u0001*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0011\u001a\u00020\u0001*\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0016\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u0019*\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeList;", "", "isHomeDeliveryFallback", "Lsb0/x;", "f", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeList;Z)Lsb0/x;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "Lsb0/m6;", "g", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;Z)Lsb0/m6;", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "c", "(Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;", "e", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliverySlot;)Z", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryPromise;", "d", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryPromise;)Z", "", "Lyd0/t;", "Lsb0/w7;", "b", "(Ljava/util/List;)Lsb0/w7;", "Lsb0/z6;", "Lsb0/b7;", "a", "(Ljava/util/List;)Lsb0/b7;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: compiled from: CheckoutDeliveryModesUiModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68732a;

        static {
            int[] iArr = new int[h5.values().length];
            try {
                iArr[h5.PICKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h5.DELIVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h5.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f68732a = iArr;
        }
    }

    public static final b7 a(List<DeliverySlotUiModel> list) {
        Object next;
        kotlin.jvm.internal.s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (e(((DeliverySlotUiModel) next).getDeliverySlot())) {
                break;
            }
        }
        DeliverySlotUiModel deliverySlotUiModel = (DeliverySlotUiModel) next;
        return deliverySlotUiModel != null ? new b7.Fallback(deliverySlotUiModel, null, null, 6, null) : new b7.Available(list);
    }

    public static final w7 b(List<DeliveryPromiseUiModel> list) {
        Object next;
        kotlin.jvm.internal.s.i(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (c(((DeliveryPromiseUiModel) next).getDeliveryPromise())) {
                break;
            }
        }
        DeliveryPromiseUiModel deliveryPromiseUiModel = (DeliveryPromiseUiModel) next;
        if (deliveryPromiseUiModel != null) {
            return new w7.Fallback(deliveryPromiseUiModel, null, null, 6, null);
        }
        if (list == null || !list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.s.e(((DeliveryPromiseUiModel) it2.next()).getDeliveryPromise().getPromiseStatus(), "NO_ALLOCATION")) {
                    return new w7.Promised(list);
                }
            }
        }
        return w7.b.f68718a;
    }

    public static final boolean c(DeliveryPromise deliveryPromise) {
        String id2;
        kotlin.jvm.internal.s.i(deliveryPromise, "<this>");
        return kotlin.jvm.internal.s.e(deliveryPromise.getFallback(), Boolean.TRUE) && (id2 = deliveryPromise.getId()) != null && x60.r.T(id2, l6.PICKUP_IN_STORE.getPrefix(), true);
    }

    public static final boolean d(com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryPromise deliveryPromise) {
        String uid;
        kotlin.jvm.internal.s.i(deliveryPromise, "<this>");
        if (!kotlin.jvm.internal.s.e(deliveryPromise.getFallback(), Boolean.TRUE)) {
            return false;
        }
        String uid2 = deliveryPromise.getUid();
        return (uid2 != null && x60.r.T(uid2, l6.PICKUP_IN_STORE.getPrefix(), true)) || ((uid = deliveryPromise.getUid()) != null && x60.r.T(uid, l6.HOME_DELIVERY.getPrefix(), true));
    }

    public static final boolean e(DeliverySlot deliverySlot) {
        String deliveryPromise;
        kotlin.jvm.internal.s.i(deliverySlot, "<this>");
        return kotlin.jvm.internal.s.e(deliverySlot.getFallback(), Boolean.TRUE) && (deliveryPromise = deliverySlot.getDeliveryPromise()) != null && x60.r.V(deliveryPromise, l6.HOME_DELIVERY.getPrefix(), false, 2, null);
    }

    public static final CheckoutDeliveryModesUiModel f(DeliveryModeList deliveryModeList, boolean z11) {
        kotlin.jvm.internal.s.i(deliveryModeList, "<this>");
        List<DeliveryMode> deliveryModes = deliveryModeList.getDeliveryModes();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(deliveryModes, 10));
        Iterator<T> it = deliveryModes.iterator();
        while (it.hasNext()) {
            arrayList.add(g((DeliveryMode) it.next(), z11));
        }
        return new CheckoutDeliveryModesUiModel(arrayList);
    }

    public static final DeliveryModeUiModel g(DeliveryMode deliveryMode, boolean z11) {
        h5 next;
        kotlin.jvm.internal.s.i(deliveryMode, "<this>");
        Iterator<h5> it = h5.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.s.e(next.getCode(), deliveryMode.getType())) {
                break;
            }
        }
        h5 h5Var = next;
        if (h5Var == null) {
            h5Var = h5.NONE;
        }
        Price deliveryCost = deliveryMode.getDeliveryCost();
        Double value = deliveryCost != null ? deliveryCost.getValue() : null;
        Context contextA = nl.kruidvat.customer.app.core.b.a();
        String string = "";
        if (kotlin.jvm.internal.s.b(value, 0.0d) || value == null) {
            int i11 = a.f68732a[h5Var.ordinal()];
            if (i11 == 1) {
                string = contextA.getString(nl.kruidvat.voordeelkaart.R.string.checkout_free_pickup_label);
            } else if (i11 == 2) {
                string = contextA.getString(nl.kruidvat.voordeelkaart.R.string.checkout_free_delivery_label);
            } else if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            String str = C1428i.a().getSymbol() + C1435p.f(deliveryMode.getDeliveryCost());
            int i12 = a.f68732a[h5Var.ordinal()];
            if (i12 == 1) {
                string = contextA.getString(nl.kruidvat.voordeelkaart.R.string.store_delivery_promise_day, str);
            } else if (i12 == 2) {
                string = z11 ? contextA.getString(nl.kruidvat.voordeelkaart.R.string.checkout_fallback_hd_delivery_costs_label, str) : contextA.getString(nl.kruidvat.voordeelkaart.R.string.checkout_delivery_with_price_label, str);
            } else if (i12 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        kotlin.jvm.internal.s.f(string);
        return new DeliveryModeUiModel(h5Var, deliveryMode.getCode(), string);
    }
}
