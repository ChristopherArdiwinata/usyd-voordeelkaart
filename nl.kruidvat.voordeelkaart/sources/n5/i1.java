package n5;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2392f1;
import kotlin.InterfaceC2407j0;
import kotlin.InterfaceC2408j1;
import kotlin.InterfaceC2412k1;
import kotlin.InterfaceC2432p1;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: NodeKind.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000b\u001a'\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0018\u0010\b\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001b\"\u001c\u0010 \u001a\u00020\u0015*\u0006\u0012\u0002\b\u00030\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lo4/m$b;", "element", "", "f", "(Lo4/m$b;)I", "Lo4/m$c;", "node", "g", "(Lo4/m$c;)I", "Ll30/j0;", "d", "(Lo4/m$c;)V", "a", "e", "remainingSet", "phase", "b", "(Lo4/m$c;II)V", "selfKindSet", "c", "Lt4/z;", "", "j", "(Lt4/z;)Z", "h", "Lf2/p0;", "", "Lf2/p0;", "classToKindSetMap", "Ln5/h1;", "i", "(I)Z", "includeSelfInTraversal", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f2.p0<Object> f51231a = f2.z0.b();

    public static final void a(m.c cVar) {
        if (!cVar.getIsAttached()) {
            k5.a.c("autoInvalidateInsertedNode called on unattached node");
        }
        b(cVar, -1, 1);
    }

    public static final void b(m.c cVar, int i11, int i12) {
        if (!(cVar instanceof m)) {
            c(cVar, i11 & cVar.getKindSet(), i12);
            return;
        }
        m mVar = (m) cVar;
        c(cVar, mVar.getSelfKindSet() & i11, i12);
        int i13 = (~mVar.getSelfKindSet()) & i11;
        for (m.c cVarA3 = mVar.getDelegate(); cVarA3 != null; cVarA3 = cVarA3.getChild()) {
            b(cVarA3, i13, i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(m.c cVar, int i11, int i12) {
        if (i12 != 0 || cVar.getShouldAutoInvalidate()) {
            if ((h1.a(2) & i11) != 0 && (cVar instanceof e0)) {
                h0.b((e0) cVar);
                if (i12 == 2) {
                    k.l(cVar, h1.a(2)).u3();
                }
            }
            if ((h1.a(128) & i11) != 0 && i12 != 2) {
                k.q(cVar).S0();
            }
            if ((h1.a(4194304) & i11) != 0 && i12 != 2) {
                j0.I1(k.q(cVar), false, 1, null);
            }
            if ((h1.a(256) & i11) != 0 && (cVar instanceof v)) {
                if (i12 == 1) {
                    j0 j0VarQ = k.q(cVar);
                    j0VarQ.R1(j0VarQ.getGloballyPositionedObservers() + 1);
                } else if (i12 == 2) {
                    k.q(cVar).R1(r1.getGloballyPositionedObservers() - 1);
                }
                if (i12 != 2) {
                    k.q(cVar).T0();
                }
            }
            if ((h1.a(4) & i11) != 0 && (cVar instanceof t)) {
                u.a((t) cVar);
            }
            if ((h1.a(8) & i11) != 0 && (cVar instanceof a2)) {
                k.q(cVar).f2(true);
            }
            if ((h1.a(64) & i11) != 0 && (cVar instanceof t1)) {
                u1.a((t1) cVar);
            }
            if ((h1.a(2048) & i11) != 0 && (cVar instanceof t4.z)) {
                t4.z zVar = (t4.z) cVar;
                if (j(zVar)) {
                    t4.a0.a(zVar);
                }
            }
            if ((i11 & h1.a(4096)) == 0 || !(cVar instanceof t4.j)) {
                return;
            }
            t4.k.a((t4.j) cVar);
        }
    }

    public static final void d(m.c cVar) {
        if (!cVar.getIsAttached()) {
            k5.a.c("autoInvalidateRemovedNode called on unattached node");
        }
        b(cVar, -1, 2);
    }

    public static final void e(m.c cVar) {
        if (!cVar.getIsAttached()) {
            k5.a.c("autoInvalidateUpdatedNode called on unattached node");
        }
        b(cVar, -1, 0);
    }

    public static final int f(m.b bVar) {
        int iA = h1.a(1);
        if (bVar instanceof InterfaceC2407j0) {
            iA |= h1.a(2);
        }
        if (bVar instanceof s4.j) {
            iA |= h1.a(4);
        }
        if (bVar instanceof u5.v) {
            iA |= h1.a(8);
        }
        if (bVar instanceof h5.g0) {
            iA |= h1.a(16);
        }
        if ((bVar instanceof m5.d) || (bVar instanceof m5.j)) {
            iA |= h1.a(32);
        }
        if (bVar instanceof t4.i) {
            iA |= h1.a(4096);
        }
        if (bVar instanceof t4.r) {
            iA |= h1.a(2048);
        }
        if (bVar instanceof InterfaceC2392f1) {
            iA |= h1.a(256);
        }
        if (bVar instanceof InterfaceC2432p1) {
            iA |= h1.a(64);
        }
        if (bVar instanceof InterfaceC2408j1) {
            iA |= h1.a(4194304);
        }
        if (bVar instanceof InterfaceC2412k1) {
            iA |= h1.a(128);
        }
        return bVar instanceof r5.a ? h1.a(524288) | iA : iA;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int g(o4.m.c r5) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.i1.g(o4.m$c):int");
    }

    public static final int h(m.c cVar) {
        if (!(cVar instanceof m)) {
            return g(cVar);
        }
        m mVar = (m) cVar;
        int iB3 = mVar.getSelfKindSet();
        for (m.c cVarA3 = mVar.getDelegate(); cVarA3 != null; cVarA3 = cVarA3.getChild()) {
            iB3 |= h(cVarA3);
        }
        return iB3;
    }

    public static final boolean i(int i11) {
        return ((h1.a(128) & i11) != 0) | ((i11 & h1.a(4194304)) != 0);
    }

    private static final boolean j(t4.z zVar) {
        e eVar = e.f51150b;
        eVar.r();
        zVar.j2(eVar);
        return eVar.q();
    }
}
