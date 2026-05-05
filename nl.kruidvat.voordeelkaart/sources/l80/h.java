package l80;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.DeliveryPromise;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: PickupViewDeliverySlotEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\n\u0010\u0013¨\u0006\u0014"}, d2 = {"Ll80/h;", "Lh80/a;", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "deliveryPromise", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "store", "", "inStoresList", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;Z)V", "b", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "a", "()Lcom/ovolab/asw/consumer2/network/model/store/DeliveryPromise;", "c", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "d", "Z", "()Z", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeliveryPromise deliveryPromise;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final StoreMasterData store;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean inStoresList;

    public h(DeliveryPromise deliveryPromise, StoreMasterData store, boolean z11) {
        s.i(deliveryPromise, "deliveryPromise");
        s.i(store, "store");
        this.deliveryPromise = deliveryPromise;
        this.store = store;
        this.inStoresList = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DeliveryPromise getDeliveryPromise() {
        return this.deliveryPromise;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getInStoresList() {
        return this.inStoresList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final StoreMasterData getStore() {
        return this.store;
    }
}
