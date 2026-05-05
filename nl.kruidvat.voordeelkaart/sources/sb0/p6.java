package sb0;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryOrderEntryGroup;
import java.util.List;
import kotlin.Metadata;
import lb0.KVOrderEntriesUiModel;

/* JADX INFO: compiled from: DeliveryOrderEntryGroupUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u00020\f*\u00020\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;", "", "entryGroupNumber", "", OTUXParamsKeys.OT_UX_TITLE, "seller", "subtitle", "Lsb0/n6;", "type", "Lsb0/o6;", "b", "(Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryOrderEntryGroup;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsb0/n6;)Lsb0/o6;", "Llb0/f;", "a", "(Lsb0/o6;)Llb0/f;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p6 {
    public static final KVOrderEntriesUiModel a(DeliveryOrderEntryGroupUiModel deliveryOrderEntryGroupUiModel) {
        kotlin.jvm.internal.s.i(deliveryOrderEntryGroupUiModel, "<this>");
        String title = deliveryOrderEntryGroupUiModel.getTitle();
        String seller = deliveryOrderEntryGroupUiModel.getSeller();
        List<OrderEntry> entries = deliveryOrderEntryGroupUiModel.getDeliveryOrderEntryGroup().getEntries();
        if (entries == null) {
            entries = kotlin.collections.u.n();
        }
        return new KVOrderEntriesUiModel(title, seller, false, null, null, null, null, null, lb0.g.e(entries), 252, null);
    }

    public static final DeliveryOrderEntryGroupUiModel b(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, n6 type) {
        kotlin.jvm.internal.s.i(deliveryOrderEntryGroup, "<this>");
        kotlin.jvm.internal.s.i(type, "type");
        return new DeliveryOrderEntryGroupUiModel(deliveryOrderEntryGroup, i11, str, str2, str3, null, type, false, null, null, null, null, null, null, null, null, null, 130976, null);
    }

    public static /* synthetic */ DeliveryOrderEntryGroupUiModel c(DeliveryOrderEntryGroup deliveryOrderEntryGroup, int i11, String str, String str2, String str3, n6 n6Var, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            str = null;
        }
        if ((i12 & 4) != 0) {
            str2 = null;
        }
        if ((i12 & 8) != 0) {
            str3 = null;
        }
        return b(deliveryOrderEntryGroup, i11, str, str2, str3, n6Var);
    }
}
