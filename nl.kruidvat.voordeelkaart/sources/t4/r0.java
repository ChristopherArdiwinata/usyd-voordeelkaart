package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.d1;
import n5.f1;
import n5.h1;
import o4.m;
import t4.g;

/* JADX INFO: compiled from: FocusTraversal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\r\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\"\u0018\u0010\u0016\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012¨\u0006\u0019"}, d2 = {"Lt4/o0;", "Lt4/g;", "focusDirection", "Ll6/u;", "layoutDirection", "Lt4/d0;", "a", "(Lt4/o0;ILl6/u;)Lt4/d0;", "Lu4/g;", "previouslyFocusedRect", "Lkotlin/Function1;", "", "onFound", "e", "(Lt4/o0;ILl6/u;Lu4/g;Lz30/l;)Ljava/lang/Boolean;", "d", "(Lt4/o0;)Lu4/g;", "b", "(Lt4/o0;)Lt4/o0;", "c", "g", "(Lt4/o0;)Z", "isEligibleForFocusSearch", "f", "activeChild", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {

    /* JADX INFO: compiled from: FocusTraversal.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f70976b;

        static {
            int[] iArr = new int[l6.u.values().length];
            try {
                iArr[l6.u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l6.u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f70975a = iArr;
            int[] iArr2 = new int[l0.values().length];
            try {
                iArr2[l0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[l0.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[l0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f70976b = iArr2;
        }
    }

    public static final d0 a(o0 o0Var, int i11, l6.u uVar) {
        d0 end;
        d0 d0Var;
        d0 start;
        v vVarG3 = o0Var.g3();
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.e())) {
            return vVarG3.getNext();
        }
        if (g.l(i11, companion.f())) {
            return vVarG3.getPrevious();
        }
        if (g.l(i11, companion.h())) {
            return vVarG3.getUp();
        }
        if (g.l(i11, companion.a())) {
            return vVarG3.getDown();
        }
        if (g.l(i11, companion.d())) {
            int i12 = a.f70975a[uVar.ordinal()];
            if (i12 == 1) {
                start = vVarG3.getStart();
            } else {
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                start = vVarG3.getEnd();
            }
            d0Var = start != d0.INSTANCE.b() ? start : null;
            return d0Var == null ? vVarG3.getLeft() : d0Var;
        }
        if (g.l(i11, companion.g())) {
            int i13 = a.f70975a[uVar.ordinal()];
            if (i13 == 1) {
                end = vVarG3.getEnd();
            } else {
                if (i13 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                end = vVarG3.getStart();
            }
            d0Var = end != d0.INSTANCE.b() ? end : null;
            return d0Var == null ? vVarG3.getRight() : d0Var;
        }
        if (!g.l(i11, companion.b()) && !g.l(i11, companion.c())) {
            throw new IllegalStateException("invalid FocusDirection");
        }
        b bVar = new b(i11, null);
        s focusOwner = n5.k.r(o0Var).getFocusOwner();
        o0 o0VarM = focusOwner.m();
        if (g.l(i11, companion.b())) {
            vVarG3.n().invoke(bVar);
        } else {
            vVarG3.o().invoke(bVar);
        }
        return bVar.getIsCanceled() ? d0.INSTANCE.a() : o0VarM != focusOwner.m() ? d0.INSTANCE.c() : d0.INSTANCE.b();
    }

    public static final o0 b(o0 o0Var) {
        o0 o0VarM = n5.k.r(o0Var).getFocusOwner().m();
        if (o0VarM == null || !o0VarM.getIsAttached()) {
            return null;
        }
        return o0VarM;
    }

    private static final o0 c(o0 o0Var) {
        d1 nodes;
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = o0Var.getNode().getParent();
        n5.j0 j0VarQ = n5.k.q(o0Var);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                o0 o0Var2 = (o0) cVarJ;
                                if (o0Var2.g3().getCanFocus()) {
                                    return o0Var2;
                                }
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return null;
    }

    public static final u4.g d(o0 o0Var) {
        InterfaceC2371a0 interfaceC2371a0F;
        if (!o0Var.getIsAttached()) {
            return u4.g.INSTANCE.a();
        }
        f1 coordinator = o0Var.getCoordinator();
        if (coordinator != null && (interfaceC2371a0F = C2375b0.f(coordinator)) != null) {
            if (!interfaceC2371a0F.d()) {
                interfaceC2371a0F = null;
            }
            if (interfaceC2371a0F != null) {
                return o0Var.h3(interfaceC2371a0F);
            }
        }
        return u4.g.INSTANCE.a();
    }

    public static final Boolean e(o0 o0Var, int i11, l6.u uVar, u4.g gVar, z30.l<? super o0, Boolean> lVar) {
        int iG;
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.e()) || g.l(i11, companion.f())) {
            return Boolean.valueOf(u0.f(o0Var, i11, lVar));
        }
        if (g.l(i11, companion.d()) || g.l(i11, companion.g()) || g.l(i11, companion.h()) || g.l(i11, companion.a())) {
            return w0.t(o0Var, i11, gVar, lVar);
        }
        if (!g.l(i11, companion.b())) {
            if (g.l(i11, companion.c())) {
                o0 o0VarB = b(o0Var);
                o0 o0VarC = o0VarB != null ? c(o0VarB) : null;
                return Boolean.valueOf((o0VarC == null || kotlin.jvm.internal.s.e(o0VarC, o0Var)) ? false : lVar.invoke(o0VarC).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) g.n(i11))).toString());
        }
        int i12 = a.f70975a[uVar.ordinal()];
        if (i12 == 1) {
            iG = companion.g();
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iG = companion.d();
        }
        o0 o0VarB2 = b(o0Var);
        if (o0VarB2 != null) {
            return w0.t(o0VarB2, iG, gVar, lVar);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x0040, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final t4.o0 f(t4.o0 r10) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t4.r0.f(t4.o0):t4.o0");
    }

    public static final boolean g(o0 o0Var) {
        n5.j0 layoutNode;
        f1 coordinator;
        n5.j0 layoutNode2;
        f1 coordinator2 = o0Var.getCoordinator();
        return (coordinator2 == null || (layoutNode = coordinator2.getLayoutNode()) == null || !layoutNode.F() || (coordinator = o0Var.getCoordinator()) == null || (layoutNode2 = coordinator.getLayoutNode()) == null || !layoutNode2.d()) ? false : true;
    }
}
