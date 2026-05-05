package f2;

import com.adyen.threeds2.R;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ArraySet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"E", "Lf2/b;", "", "hash", "b", "(Lf2/b;I)I", "", "key", "c", "(Lf2/b;Ljava/lang/Object;I)I", "d", "(Lf2/b;)I", "size", "Ll30/j0;", "a", "(Lf2/b;I)V", "collection"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final <E> void a(b<E> bVar, int i11) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        bVar.l(new int[i11]);
        bVar.j(new Object[i11]);
    }

    public static final <E> int b(b<E> bVar, int i11) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        try {
            return g2.a.a(bVar.getHashes(), bVar.g(), i11);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> int c(b<E> bVar, Object obj, int i11) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        int iG = bVar.g();
        if (iG == 0) {
            return -1;
        }
        int iB = b(bVar, i11);
        if (iB < 0 || kotlin.jvm.internal.s.e(obj, bVar.getArray()[iB])) {
            return iB;
        }
        int i12 = iB + 1;
        while (i12 < iG && bVar.getHashes()[i12] == i11) {
            if (kotlin.jvm.internal.s.e(obj, bVar.getArray()[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iB - 1; i13 >= 0 && bVar.getHashes()[i13] == i11; i13--) {
            if (kotlin.jvm.internal.s.e(obj, bVar.getArray()[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    public static final <E> int d(b<E> bVar) {
        kotlin.jvm.internal.s.i(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
