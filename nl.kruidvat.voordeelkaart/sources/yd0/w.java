package yd0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickupStoreResponseUiModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "Landroid/content/Context;", "context", "", "fallbackMinDays", "fallbackMaxDays", "Lyd0/v;", "a", "(Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lyd0/v;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    public static final PickupStoreResponseUiModel a(PickupStoreResponse pickupStoreResponse, Context context, String str, String str2) {
        kotlin.jvm.internal.s.i(pickupStoreResponse, "<this>");
        kotlin.jvm.internal.s.i(context, "context");
        return new PickupStoreResponseUiModel(context, pickupStoreResponse, str, str2);
    }
}
