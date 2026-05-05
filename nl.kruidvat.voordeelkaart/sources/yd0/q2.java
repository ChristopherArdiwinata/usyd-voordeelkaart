package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import kotlin.Metadata;

/* JADX INFO: compiled from: StoreStockUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "Landroid/content/Context;", "context", "Lyd0/v;", "pickupStoreResponse", "Lyd0/p2;", "a", "(Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Landroid/content/Context;Lyd0/v;)Lyd0/p2;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q2 {
    public static final StoreStockUiModel a(StoreStock storeStock, Context context, PickupStoreResponseUiModel pickupStoreResponse) {
        kotlin.jvm.internal.s.i(storeStock, "<this>");
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(pickupStoreResponse, "pickupStoreResponse");
        return new StoreStockUiModel(context, storeStock, pickupStoreResponse);
    }
}
