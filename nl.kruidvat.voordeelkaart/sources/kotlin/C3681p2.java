package kotlin;

import com.adyen.threeds2.R;
import f2.p0;
import f2.y0;
import f2.z0;
import f40.g;
import kotlin.InterfaceC3666m;
import kotlin.Metadata;
import s2.e;
import z30.l;

/* JADX INFO: renamed from: x2.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutKeyIndexMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001a"}, d2 = {"Lx2/p2;", "Lx2/q0;", "Lf40/g;", "nearestRange", "Lx2/y;", "intervalContent", "<init>", "(Lf40/g;Lx2/y;)V", "", "key", "", "c", "(Ljava/lang/Object;)I", "index", "d", "(I)Ljava/lang/Object;", "Lf2/y0;", "a", "Lf2/y0;", "map", "", "b", "[Ljava/lang/Object;", "keys", "I", "keysStartIndex", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3681p2 implements InterfaceC3683q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final y0<Object> map;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object[] keys;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int keysStartIndex;

    public C3681p2(g gVar, AbstractC3714y<?> abstractC3714y) {
        InterfaceC3666m<Interval> interfaceC3666mM = abstractC3714y.m();
        final int first = gVar.getFirst();
        if (!(first >= 0)) {
            e.c("negative nearestRange.first");
        }
        final int iMin = Math.min(gVar.getLast(), interfaceC3666mM.getSize() - 1);
        if (iMin < first) {
            this.map = z0.a();
            this.keys = new Object[0];
            this.keysStartIndex = 0;
        } else {
            int i11 = (iMin - first) + 1;
            this.keys = new Object[i11];
            this.keysStartIndex = first;
            final p0 p0Var = new p0(i11);
            interfaceC3666mM.b(first, iMin, new l() { // from class: x2.o2
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3681p2.a(first, iMin, p0Var, this, (InterfaceC3666m.a) obj);
                }
            });
            this.map = p0Var;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[LOOP:0: B:4:0x0023->B:10:0x0046, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[EDGE_INSN: B:13:0x0049->B:11:0x0049 BREAK  A[LOOP:0: B:4:0x0023->B:10:0x0046], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static l30.j0 a(int r4, int r5, f2.p0 r6, kotlin.C3681p2 r7, kotlin.InterfaceC3666m.a r8) {
        /*
            java.lang.Object r0 = r8.c()
            x2.y$a r0 = (kotlin.AbstractC3714y.a) r0
            z30.l r0 = r0.getKey()
            int r1 = r8.getStartIndex()
            int r4 = java.lang.Math.max(r4, r1)
            int r1 = r8.getStartIndex()
            int r2 = r8.getSize()
            int r1 = r1 + r2
            int r1 = r1 + (-1)
            int r5 = java.lang.Math.min(r5, r1)
            if (r4 > r5) goto L49
        L23:
            if (r0 == 0) goto L35
            int r1 = r8.getStartIndex()
            int r1 = r4 - r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r0.invoke(r1)
            if (r1 != 0) goto L39
        L35:
            java.lang.Object r1 = kotlin.C3669m2.a(r4)
        L39:
            r6.u(r1, r4)
            java.lang.Object[] r2 = r7.keys
            int r3 = r7.keysStartIndex
            int r3 = r4 - r3
            r2[r3] = r1
            if (r4 == r5) goto L49
            int r4 = r4 + 1
            goto L23
        L49:
            l30.j0 r4 = l30.j0.f45804a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3681p2.a(int, int, f2.p0, x2.p2, x2.m$a):l30.j0");
    }

    @Override // kotlin.InterfaceC3683q0
    public int c(Object key) {
        y0<Object> y0Var = this.map;
        int iB = y0Var.b(key);
        if (iB >= 0) {
            return y0Var.values[iB];
        }
        return -1;
    }

    @Override // kotlin.InterfaceC3683q0
    public Object d(int index) {
        Object[] objArr = this.keys;
        int i11 = index - this.keysStartIndex;
        if (i11 < 0 || i11 >= objArr.length) {
            return null;
        }
        return objArr[i11];
    }
}
