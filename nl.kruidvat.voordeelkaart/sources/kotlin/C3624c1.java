package kotlin;

import com.adyen.threeds2.R;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: x2.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00000\nj\b\u0012\u0004\u0012\u00020\u0000`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lx2/a1;", "T", "", "firstVisibleIndex", "lastVisibleIndex", "", "positionedItems", "stickingItems", "c", "(IILjava/util/List;Ljava/util/List;)Ljava/util/List;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "a", "Ljava/util/Comparator;", "LazyLayoutMeasuredItemIndexComparator", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3624c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<InterfaceC3614a1> f85340a = new Comparator() { // from class: x2.b1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C3624c1.b((InterfaceC3614a1) obj, (InterfaceC3614a1) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(InterfaceC3614a1 interfaceC3614a1, InterfaceC3614a1 interfaceC3614a12) {
        return s.k(interfaceC3614a1.getIndex(), interfaceC3614a12.getIndex());
    }

    public static final <T extends InterfaceC3614a1> List<T> c(int i11, int i12, List<? extends T> list, List<? extends T> list2) {
        if (list.isEmpty()) {
            return u.n();
        }
        List<T> listN1 = u.n1(list2);
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            T t11 = list.get(i13);
            int index = t11.getIndex();
            if (i11 <= index && index <= i12) {
                listN1.add(t11);
            }
        }
        u.C(listN1, f85340a);
        return listN1;
    }
}
