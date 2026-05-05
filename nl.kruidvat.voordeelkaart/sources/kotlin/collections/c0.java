package kotlin.collections;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: ReversedViews.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\u001a\u001f\u0010\u0003\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"", "", "index", "V", "(Ljava/util/List;I)I", "X", "W", "T", "(Ljava/util/List;)Ljava/util/List;", "", "U", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
public class c0 extends b0 {
    public static <T> List<T> T(List<? extends T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        return new y0(list);
    }

    public static <T> List<T> U(List<T> list) {
        kotlin.jvm.internal.s.i(list, "<this>");
        return new x0(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V(List<?> list, int i11) {
        if (i11 >= 0 && i11 <= w.p(list)) {
            return w.p(list) - i11;
        }
        throw new IndexOutOfBoundsException("Element index " + i11 + " must be in range [" + new f40.g(0, w.p(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int W(List<?> list, int i11) {
        return w.p(list) - i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int X(List<?> list, int i11) {
        if (i11 >= 0 && i11 <= list.size()) {
            return list.size() - i11;
        }
        throw new IndexOutOfBoundsException("Position index " + i11 + " must be in range [" + new f40.g(0, list.size()) + "].");
    }
}
