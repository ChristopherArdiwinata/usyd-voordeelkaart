package f2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SparseArrayCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"E", "Lf2/m1;", "", "key", "c", "(Lf2/m1;I)Ljava/lang/Object;", "Ll30/j0;", "d", "(Lf2/m1;)V", "", "a", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f26999a = new Object();

    public static final <E> E c(m1<E> m1Var, int i11) {
        E e11;
        kotlin.jvm.internal.s.i(m1Var, "<this>");
        int iA = g2.a.a(m1Var.f26994b, m1Var.f26996d, i11);
        if (iA < 0 || (e11 = (E) m1Var.f26995c[iA]) == f26999a) {
            return null;
        }
        return e11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void d(m1<E> m1Var) {
        int i11 = m1Var.f26996d;
        int[] iArr = m1Var.f26994b;
        Object[] objArr = m1Var.f26995c;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != f26999a) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        m1Var.f26993a = false;
        m1Var.f26996d = i12;
    }
}
