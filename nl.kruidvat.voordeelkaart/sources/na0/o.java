package na0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import ga0.PromoBlockComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: GandalfHomeRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lna0/o;", "Lna0/a;", "Landroid/content/Context;", "context", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "<init>", "(Landroid/content/Context;Lcom/ovolab/aswgandalf/repository/e;)V", "", "e", "(Landroid/content/Context;)Ljava/lang/String;", "", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "components", "l", "(Ljava/util/List;)Ljava/util/List;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context context, com.ovolab.aswgandalf.repository.e gandalfRepository) {
        super(context, gandalfRepository);
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
    }

    @Override // na0.a
    public String e(Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        return KVApp.INSTANCE.get().D(nl.kruidvat.customer.app.core.b.c(), aa0.a.GandalfHomePageUrl);
    }

    @Override // na0.a
    public List<GandalfComponent> l(List<? extends GandalfComponent> components) {
        List<GandalfComponent> listN1;
        Double d11 = (Double) KVApp.INSTANCE.get().E(aa0.a.MaxHomePromoBannersBlockSize);
        int iDoubleValue = d11 != null ? (int) d11.doubleValue() : 3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (components != null) {
            for (GandalfComponent gandalfComponent : components) {
                if (gandalfComponent instanceof GandalfPromoBannerComponent) {
                    arrayList2.add(gandalfComponent);
                } else if (!arrayList2.isEmpty()) {
                    arrayList.add(new PromoBlockComponent(arrayList2));
                    arrayList2 = new ArrayList();
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.add(new PromoBlockComponent(arrayList2));
        }
        Boolean bool = (Boolean) KVApp.INSTANCE.get().E(aa0.a.ShouldEnableMaxHomePromoBannersBlockSize);
        if (components == null || (listN1 = kotlin.collections.u.n1(components)) == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<GandalfPromoBannerComponent> listA = ((PromoBlockComponent) it.next()).a();
            if (!listA.isEmpty()) {
                List<GandalfPromoBannerComponent> listB1 = kotlin.jvm.internal.s.e(bool, Boolean.TRUE) ? kotlin.collections.u.b1(listA, iDoubleValue) : listA;
                listN1.add(listN1.indexOf(kotlin.collections.u.s0(listB1)), new PromoBlockComponent(listB1));
                listN1.removeAll(listA);
            }
        }
        return listN1;
    }
}
