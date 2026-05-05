package j90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import sb0.y;

/* JADX INFO: compiled from: FirebasePickupViewDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lj90/o;", "Lf90/a;", "", "inStoresList", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "deliveryPromise", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "store", "<init>", "(ZLcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;)V", "", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Z", "getInStoresList", "()Z", "c", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "getDeliveryPromise", "()Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "d", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "getStore", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "e", "Ljava/lang/String;", "analyticsPromiseStatus", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean inStoresList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DeliveryPromise deliveryPromise;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final StoreMasterData store;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String analyticsPromiseStatus;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o(boolean r2, com.ovolab.asw.consumer2.network.model.store.DeliveryPromise r3, com.ovolab.asw.consumer2.network.model.store.StoreMasterData r4) {
        /*
            r1 = this;
            java.lang.String r0 = "deliveryPromise"
            kotlin.jvm.internal.s.i(r3, r0)
            java.lang.String r0 = "store"
            kotlin.jvm.internal.s.i(r4, r0)
            java.lang.String r0 = "view_delivery_slot"
            r1.<init>(r0)
            r1.inStoresList = r2
            r1.deliveryPromise = r3
            r1.store = r4
            java.lang.String r2 = r3.getPromiseStatus()
            if (r2 == 0) goto L53
            int r3 = r2.hashCode()
            r4 = -1810851696(0xffffffff94109890, float:-7.30023E-27)
            if (r3 == r4) goto L47
            r4 = -780482946(0xffffffffd17ac67e, float:-6.7317E10)
            if (r3 == r4) goto L3b
            r4 = -142043618(0xfffffffff788961e, float:-5.5406024E33)
            if (r3 == r4) goto L2f
            goto L53
        L2f:
            java.lang.String r3 = "NO_ALLOCATION"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L38
            goto L53
        L38:
            java.lang.String r2 = "none"
            goto L54
        L3b:
            java.lang.String r3 = "PARTIAL_ALLOCATION"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L44
            goto L53
        L44:
            java.lang.String r2 = "part"
            goto L54
        L47:
            java.lang.String r3 = "FULL_ALLOCATION"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L50
            goto L53
        L50:
            java.lang.String r2 = "full"
            goto L54
        L53:
            r2 = 0
        L54:
            r1.analyticsPromiseStatus = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.o.<init>(boolean, com.ovolab.asw.consumer2.network.model.store.DeliveryPromise, com.ovolab.asw.consumer2.network.model.store.StoreMasterData):void");
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        boolean zC = y.c(this.deliveryPromise);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "ecommerce");
        g80.b.e(linkedHashMap, "event_category", "PUIS");
        g80.b.e(linkedHashMap, "event_label", zC ? "CCS:full" : this.analyticsPromiseStatus);
        g80.b.e(linkedHashMap, "event_context", this.inStoresList ? "list" : "selected");
        Double deliveryCost = this.deliveryPromise.getDeliveryCost();
        g80.b.b(linkedHashMap, "delivery_value", Double.valueOf(deliveryCost != null ? deliveryCost.doubleValue() : 0.0d));
        g80.b.e(linkedHashMap, "store_id", this.store.getCode());
        return linkedHashMap;
    }
}
