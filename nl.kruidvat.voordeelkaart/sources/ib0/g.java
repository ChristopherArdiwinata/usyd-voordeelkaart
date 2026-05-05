package ib0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.Product;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C1437r;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KVCartUiModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "", "Lib0/i;", "offlineEntries", "", "onlineEntries", "", "isMiniCart", "Lib0/f;", "a", "(Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Ljava/util/List;Ljava/util/List;Z)Lib0/f;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final KVCartUiModel a(Cart cart, List<KVOfflineOrderEntryUiModel> list, List<String> list2, boolean z11) {
        boolean z12;
        Product product;
        s.i(cart, "<this>");
        List<OrderEntry> entries = cart.getEntries();
        ArrayList arrayList = null;
        List<KVOnlineOrderEntryUiModel> listE = entries != null ? lb0.g.e(entries) : null;
        if (listE != null) {
            ArrayList arrayList2 = new ArrayList(u.y(listE, 10));
            Iterator<T> it = listE.iterator();
            while (true) {
                boolean z13 = true;
                if (!it.hasNext()) {
                    break;
                }
                KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = (KVOnlineOrderEntryUiModel) it.next();
                if (list2 == null) {
                    z12 = false;
                } else if (list2.isEmpty()) {
                    z13 = false;
                    z12 = z13;
                } else {
                    for (String str : list2) {
                        OrderEntry entry = kVOnlineOrderEntryUiModel.getEntry();
                        if (s.e(str, (entry == null || (product = entry.getProduct()) == null) ? null : C1437r.b(product))) {
                            break;
                        }
                    }
                    z13 = false;
                    z12 = z13;
                }
                arrayList2.add(KVOnlineOrderEntryUiModel.d(kVOnlineOrderEntryUiModel, null, z12, null, false, false, false, 61, null));
            }
            if (z11) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList2) {
                    OrderEntry entry2 = ((KVOnlineOrderEntryUiModel) obj).getEntry();
                    List<MissedPromotion> missedOfferMessages = entry2 != null ? entry2.getMissedOfferMessages() : null;
                    if (!(missedOfferMessages == null || missedOfferMessages.isEmpty())) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = arrayList3;
            } else {
                arrayList = arrayList2;
            }
        }
        return new KVCartUiModel(cart, arrayList, list);
    }

    public static /* synthetic */ KVCartUiModel b(Cart cart, List list, List list2, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        if ((i11 & 2) != 0) {
            list2 = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return a(cart, list, list2, z11);
    }
}
