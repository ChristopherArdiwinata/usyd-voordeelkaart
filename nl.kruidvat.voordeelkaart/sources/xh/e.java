package xh;

import com.adyen.checkout.components.core.InputDetail;
import com.adyen.checkout.components.core.Issuer;
import com.adyen.checkout.components.core.Item;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import yh.IssuerModel;

/* JADX INFO: compiled from: IssuersUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000*\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"", "Lcom/adyen/checkout/components/core/Issuer;", "Lcom/adyen/checkout/core/Environment;", "environment", "Lyh/e;", "b", "(Ljava/util/List;Lcom/adyen/checkout/core/Environment;)Ljava/util/List;", "Lcom/adyen/checkout/components/core/InputDetail;", "a", "issuer-list_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final List<IssuerModel> a(List<InputDetail> list, Environment environment) {
        s.i(environment, "environment");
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
            IssuerModel issuerModel = (id2 == null || name == null) ? null : new IssuerModel(id2, name, environment);
            if (issuerModel != null) {
                arrayList2.add(issuerModel);
            }
        }
        return arrayList2;
    }

    public static final List<IssuerModel> b(List<Issuer> list, Environment environment) {
        s.i(list, "<this>");
        s.i(environment, "environment");
        ArrayList arrayList = new ArrayList();
        for (Issuer issuer : list) {
            String id2 = issuer.getId();
            String name = issuer.getName();
            IssuerModel issuerModel = (issuer.getIsDisabled() || id2 == null || name == null) ? null : new IssuerModel(id2, name, environment);
            if (issuerModel != null) {
                arrayList.add(issuerModel);
            }
        }
        return arrayList;
    }
}
