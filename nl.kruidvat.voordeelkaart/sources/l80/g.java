package l80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PickupSelectDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Ll80/g;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "deliveryPromise", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "store", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;)V", "b", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "a", "()Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "c", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliveryPromise deliveryPromise;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final StoreMasterData store;

    public g(DeliveryPromise deliveryPromise, StoreMasterData store) {
        s.i(deliveryPromise, "deliveryPromise");
        s.i(store, "store");
        this.deliveryPromise = deliveryPromise;
        this.store = store;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeliveryPromise getDeliveryPromise() {
        return this.deliveryPromise;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StoreMasterData getStore() {
        return this.store;
    }
}
