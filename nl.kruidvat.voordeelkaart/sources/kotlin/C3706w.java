package kotlin;

import com.adyen.threeds2.R;
import f40.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3656j1;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: renamed from: x2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutBeyondBoundsState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx2/n0;", "Lx2/j1;", "pinnedItemList", "Lx2/q;", "beyondBoundsInfo", "", "", "a", "(Lx2/n0;Lx2/j1;Lx2/q;)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3706w {
    public static final List<Integer> a(InterfaceC3671n0 interfaceC3671n0, C3656j1 c3656j1, C3682q c3682q) {
        if (!c3682q.d() && c3656j1.isEmpty()) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        g gVar = c3682q.d() ? new g(c3682q.c(), Math.min(c3682q.b(), interfaceC3671n0.a() - 1)) : g.INSTANCE.a();
        int size = c3656j1.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3656j1.a aVar = c3656j1.get(i11);
            int iA = C3675o0.a(interfaceC3671n0, aVar.getKey(), aVar.getIndex());
            int first = gVar.getFirst();
            if ((iA > gVar.getLast() || first > iA) && iA >= 0 && iA < interfaceC3671n0.a()) {
                arrayList.add(Integer.valueOf(iA));
            }
        }
        int first2 = gVar.getFirst();
        int last = gVar.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
