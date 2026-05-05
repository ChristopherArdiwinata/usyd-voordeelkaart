package h8;

import com.adyen.threeds2.R;
import d8.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lh8/a;", "Lh8/b;", "<init>", "()V", "Ld8/k;", "copy", "()Ld8/k;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends EmittableLazyList {
    @Override // d8.k
    public k copy() {
        a aVar = new a();
        aVar.e(getModifier());
        aVar.k(getHorizontalAlignment());
        aVar.j(getActivityOptions());
        List<k> listB = aVar.b();
        List<k> listB2 = b();
        ArrayList arrayList = new ArrayList(u.y(listB2, 10));
        Iterator<T> it = listB2.iterator();
        while (it.hasNext()) {
            arrayList.add(((k) it.next()).copy());
        }
        listB.addAll(arrayList);
        return aVar;
    }
}
