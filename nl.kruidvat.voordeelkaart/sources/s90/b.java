package s90;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import s90.a;
import v80.h;

/* JADX INFO: compiled from: FirebaseProductAddAllToCartEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv80/h;", "Ls90/a;", "a", "(Lv80/h;)Ls90/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final a a(v80.h hVar) {
        s.i(hVar, "<this>");
        List<h.Item> listB = hVar.b();
        ArrayList arrayList = new ArrayList(u.y(listB, 10));
        for (h.Item item : listB) {
            arrayList.add(new a.Item(item.getProduct(), item.getQuantity()));
        }
        Boolean isSponsored = hVar.getIsSponsored();
        jd0.g viewType = hVar.getViewType();
        return new a(arrayList, e90.c.b(hVar.getItemListId()), e90.c.a(hVar.getItemListId()), viewType != null ? d90.d.d(viewType) : null, isSponsored);
    }
}
