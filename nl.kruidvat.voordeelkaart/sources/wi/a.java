package wi;

import com.adyen.checkout.components.core.InputDetail;
import com.adyen.checkout.components.core.Issuer;
import com.adyen.checkout.components.core.Item;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import vi.OnlineBankingModel;

/* JADX INFO: compiled from: IssuersExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"", "Lcom/adyen/checkout/components/core/Issuer;", "Lvi/b;", "b", "(Ljava/util/List;)Ljava/util/List;", "Lcom/adyen/checkout/components/core/InputDetail;", "a", "online-banking-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final List<OnlineBankingModel> a(List<InputDetail> list) {
        if (list == null) {
            list = u.n();
        }
        ArrayList<Item> arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<Item> items = ((InputDetail) it.next()).getItems();
            if (items == null) {
                items = u.n();
            }
            u.D(arrayList, items);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Item item : arrayList) {
            String id2 = item.getId();
            String name = item.getName();
            OnlineBankingModel onlineBankingModel = (id2 == null || name == null) ? null : new OnlineBankingModel(id2, name);
            if (onlineBankingModel != null) {
                arrayList2.add(onlineBankingModel);
            }
        }
        return arrayList2;
    }

    public static final List<OnlineBankingModel> b(List<Issuer> list) {
        s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Issuer issuer : list) {
            String id2 = issuer.getId();
            String name = issuer.getName();
            OnlineBankingModel onlineBankingModel = (issuer.getIsDisabled() || id2 == null || name == null) ? null : new OnlineBankingModel(id2, name);
            if (onlineBankingModel != null) {
                arrayList.add(onlineBankingModel);
            }
        }
        return arrayList;
    }
}
