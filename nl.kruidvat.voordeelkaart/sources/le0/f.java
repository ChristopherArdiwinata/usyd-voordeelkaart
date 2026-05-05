package le0;

import com.adyen.threeds2.R;
import f40.g;
import f40.k;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: IntervalUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "Lle0/a;", "a", "(Ljava/util/List;)Lle0/a;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(Float.valueOf(((CriteoFilterInterval) t11).getStart()), Float.valueOf(((CriteoFilterInterval) t12).getStart()));
        }
    }

    public static final CriteoFilterInterval a(List<CriteoFilterInterval> list) {
        s.i(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        CriteoFilterInterval criteoFilterInterval = (CriteoFilterInterval) u.E0(list);
        List listY0 = u.Y0(list, new a());
        int iIndexOf = listY0.indexOf(criteoFilterInterval);
        g gVarW = k.w(iIndexOf + 1, listY0.size());
        int first = gVarW.getFirst();
        int last = gVarW.getLast();
        if (first <= last) {
            while (true) {
                CriteoFilterInterval criteoFilterInterval2 = (CriteoFilterInterval) listY0.get(first);
                if (((double) criteoFilterInterval.getEnd()) + 0.01d >= criteoFilterInterval2.getStart()) {
                    criteoFilterInterval = new CriteoFilterInterval(criteoFilterInterval.getStart(), criteoFilterInterval2.getEnd());
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        f40.e eVarT = k.t(iIndexOf - 1, 0);
        int first2 = eVarT.getFirst();
        int last2 = eVarT.getLast();
        int step = eVarT.getStep();
        if ((step > 0 && first2 <= last2) || (step < 0 && last2 <= first2)) {
            while (true) {
                CriteoFilterInterval criteoFilterInterval3 = (CriteoFilterInterval) listY0.get(first2);
                if (((double) criteoFilterInterval3.getEnd()) + 0.01d >= criteoFilterInterval.getStart()) {
                    criteoFilterInterval = new CriteoFilterInterval(criteoFilterInterval3.getStart(), criteoFilterInterval.getEnd());
                }
                if (first2 == last2) {
                    break;
                }
                first2 += step;
            }
        }
        return criteoFilterInterval;
    }
}
