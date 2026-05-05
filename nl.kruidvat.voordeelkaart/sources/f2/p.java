package f2;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u00002\n\u0010\b\u001a\u00020\u0007\"\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u000e¨\u0006\u0010"}, d2 = {"Lf2/o;", "a", "()Lf2/o;", "", "element1", "b", "(I)Lf2/o;", "", "elements", "c", "([I)Lf2/o;", "Lf2/i0;", "d", "(I)Lf2/i0;", "Lf2/o;", "EmptyIntList", "collection"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f27007a = new i0(0);

    public static final o a() {
        return f27007a;
    }

    public static final o b(int i11) {
        return d(i11);
    }

    public static final o c(int... elements) {
        kotlin.jvm.internal.s.i(elements, "elements");
        i0 i0Var = new i0(elements.length);
        i0Var.l(i0Var._size, elements);
        return i0Var;
    }

    public static final i0 d(int i11) {
        i0 i0Var = new i0(1);
        i0Var.k(i11);
        return i0Var;
    }
}
