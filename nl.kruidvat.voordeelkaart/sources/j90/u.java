package j90;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: FirebaseSelectStoreEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lj90/u;", "Lf90/a;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "store", "", "position", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;Ljava/lang/String;)V", "", "Lg80/a;", "b", "()Ljava/util/Map;", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "getStore", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "c", "Ljava/lang/String;", "getPosition", "()Ljava/lang/String;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u extends f90.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StoreMasterData store;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String position;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(StoreMasterData store, String position) {
        super("store_select");
        kotlin.jvm.internal.s.i(store, "store");
        kotlin.jvm.internal.s.i(position, "position");
        this.store = store;
        this.position = position;
    }

    @Override // f90.a
    public Map<String, g80.a> b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        g80.b.e(linkedHashMap, "event_type", "ecommerce");
        g80.b.e(linkedHashMap, "event_category", "PUIS");
        g80.b.e(linkedHashMap, "store_id", this.store.getCode());
        g80.b.e(linkedHashMap, "position", this.position);
        return linkedHashMap;
    }
}
