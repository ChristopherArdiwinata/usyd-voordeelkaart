package kotlin;

import com.adyen.threeds2.R;
import f2.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import y30.b;

/* JADX INFO: renamed from: z3.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Lz3/i3;", "", "Lf2/i0;", "list", "b", "(Lf2/i0;)Lf2/i0;", "", "value", "Ll30/j0;", "a", "(Lf2/i0;I)V", "", "d", "(Lf2/i0;)Z", "e", "(Lf2/i0;)I", "f", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@b
public final class C3849i3 {
    public static final void a(i0 i0Var, int i11) {
        if (i0Var._size == 0 || !(i0Var.e(0) == i11 || i0Var.e(i0Var._size - 1) == i11)) {
            int i12 = i0Var._size;
            i0Var.k(i11);
            while (i12 > 0) {
                int i13 = ((i12 + 1) >>> 1) - 1;
                int iE = i0Var.e(i13);
                if (i11 <= iE) {
                    break;
                }
                i0Var.r(i12, iE);
                i12 = i13;
            }
            i0Var.r(i12, i11);
        }
    }

    public static /* synthetic */ i0 c(i0 i0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int i12 = 1;
        if ((i11 & 1) != 0) {
            i0Var = new i0(0, i12, null);
        }
        return b(i0Var);
    }

    public static final boolean d(i0 i0Var) {
        return i0Var._size != 0;
    }

    public static final int e(i0 i0Var) {
        return i0Var.d();
    }

    public static final int f(i0 i0Var) {
        int iE;
        int i11 = i0Var._size;
        int iE2 = i0Var.e(0);
        while (i0Var._size != 0 && i0Var.e(0) == iE2) {
            i0Var.r(0, i0Var.i());
            i0Var.p(i0Var._size - 1);
            int i12 = i0Var._size;
            int i13 = i12 >>> 1;
            int i14 = 0;
            while (i14 < i13) {
                int iE3 = i0Var.e(i14);
                int i15 = (i14 + 1) * 2;
                int i16 = i15 - 1;
                int iE4 = i0Var.e(i16);
                if (i15 >= i12 || (iE = i0Var.e(i15)) <= iE4) {
                    if (iE4 > iE3) {
                        i0Var.r(i14, iE4);
                        i0Var.r(i16, iE3);
                        i14 = i16;
                    }
                } else if (iE > iE3) {
                    i0Var.r(i14, iE);
                    i0Var.r(i15, iE3);
                    i14 = i15;
                }
            }
        }
        return iE2;
    }

    public static i0 b(i0 i0Var) {
        return i0Var;
    }
}
