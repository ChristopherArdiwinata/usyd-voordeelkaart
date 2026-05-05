package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.d1;
import n5.h1;
import n5.l1;
import o4.m;
import t4.d0;

/* JADX INFO: compiled from: FocusTransactions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0003\u001a'\u0010\t\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\u0001*\u00020\u00002\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"Lt4/o0;", "", "i", "(Lt4/o0;)Z", "forced", "refreshFocusEvents", "b", "(Lt4/o0;ZZ)Z", "d", "a", "Lt4/g;", "focusDirection", "Lu4/g;", "previouslyFocusedRect", "j", "(Lt4/o0;Lt4/g;Lu4/g;)Z", "l", "(Lt4/o0;)Lt4/o0;", "Lt4/c;", "h", "(Lt4/o0;I)Lt4/c;", "e", "f", "g", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q0 {

    /* JADX INFO: compiled from: FocusTransactions.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70973a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70973a = iArr;
        }
    }

    /* JADX INFO: compiled from: FocusTransactions.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f70974b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o0 o0Var) {
            super(0);
            this.f70974b = o0Var;
        }

        public final void a() {
            this.f70974b.g3();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    private static final boolean a(o0 o0Var, boolean z11, boolean z12) {
        o0 o0VarF = r0.f(o0Var);
        if (o0VarF != null) {
            return b(o0VarF, z11, z12);
        }
        return true;
    }

    public static final boolean b(o0 o0Var, boolean z11, boolean z12) {
        int i11 = a.f70973a[o0Var.d0().ordinal()];
        if (i11 == 1) {
            if (!o4.i.isOptimizedFocusEventDispatchEnabled) {
                n5.k.r(o0Var).getFocusOwner().x(null);
                if (z12) {
                    o0Var.f3(l0.Active, l0.Inactive);
                }
            }
            return true;
        }
        if (i11 == 2) {
            if (z11 && !o4.i.isOptimizedFocusEventDispatchEnabled) {
                n5.k.r(o0Var).getFocusOwner().x(null);
                if (z12) {
                    o0Var.f3(l0.Captured, l0.Inactive);
                }
            }
            return z11;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!a(o0Var, z11, z12)) {
            return false;
        }
        if (z12) {
            o0Var.f3(l0.ActiveParent, l0.Inactive);
        }
        return true;
    }

    public static /* synthetic */ boolean c(o0 o0Var, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return b(o0Var, z11, z12);
    }

    private static final boolean d(o0 o0Var) {
        l1.a(o0Var, new b(o0Var));
        int i11 = a.f70973a[o0Var.d0().ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            n5.k.r(o0Var).getFocusOwner().x(o0Var);
        }
        return true;
    }

    public static final c e(o0 o0Var, int i11) {
        int i12 = a.f70973a[o0Var.d0().ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return c.Cancelled;
            }
            if (i12 == 3) {
                c cVarE = e(l(o0Var), i11);
                if (cVarE == c.None) {
                    cVarE = null;
                }
                return cVarE == null ? g(o0Var, i11) : cVarE;
            }
            if (i12 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return c.None;
    }

    private static final c f(o0 o0Var, int i11) {
        if (!o0Var.isProcessingCustomEnter) {
            o0Var.isProcessingCustomEnter = true;
            try {
                v vVarG3 = o0Var.g3();
                t4.b bVar = new t4.b(i11, null);
                s focusOwner = n5.k.r(o0Var).getFocusOwner();
                o0 o0VarM = focusOwner.m();
                vVarG3.n().invoke(bVar);
                o0 o0VarM2 = focusOwner.m();
                if (bVar.getIsCanceled()) {
                    d0.Companion companion = d0.INSTANCE;
                    d0 d0VarA = companion.a();
                    if (d0VarA == companion.a()) {
                        return c.Cancelled;
                    }
                    if (d0VarA == companion.c()) {
                        return c.Redirected;
                    }
                    return d0.g(d0VarA, 0, 1, null) ? c.Redirected : c.RedirectCancelled;
                }
                if (o0VarM != o0VarM2 && o0VarM2 != null) {
                    d0.Companion companion2 = d0.INSTANCE;
                    d0 d0VarC = companion2.c();
                    if (d0VarC == companion2.a()) {
                        return c.Cancelled;
                    }
                    if (d0VarC == companion2.c()) {
                        return c.Redirected;
                    }
                    return d0.g(d0VarC, 0, 1, null) ? c.Redirected : c.RedirectCancelled;
                }
            } finally {
                o0Var.isProcessingCustomEnter = false;
            }
        }
        return c.None;
    }

    private static final c g(o0 o0Var, int i11) {
        if (!o0Var.isProcessingCustomExit) {
            o0Var.isProcessingCustomExit = true;
            try {
                v vVarG3 = o0Var.g3();
                t4.b bVar = new t4.b(i11, null);
                s focusOwner = n5.k.r(o0Var).getFocusOwner();
                o0 o0VarM = focusOwner.m();
                vVarG3.o().invoke(bVar);
                o0 o0VarM2 = focusOwner.m();
                if (bVar.getIsCanceled()) {
                    d0.Companion companion = d0.INSTANCE;
                    d0 d0VarA = companion.a();
                    if (d0VarA == companion.a()) {
                        return c.Cancelled;
                    }
                    if (d0VarA == companion.c()) {
                        return c.Redirected;
                    }
                    return d0.g(d0VarA, 0, 1, null) ? c.Redirected : c.RedirectCancelled;
                }
                if (o0VarM != o0VarM2 && o0VarM2 != null) {
                    d0.Companion companion2 = d0.INSTANCE;
                    d0 d0VarC = companion2.c();
                    if (d0VarC == companion2.a()) {
                        return c.Cancelled;
                    }
                    if (d0VarC == companion2.c()) {
                        return c.Redirected;
                    }
                    return d0.g(d0VarC, 0, 1, null) ? c.Redirected : c.RedirectCancelled;
                }
            } finally {
                o0Var.isProcessingCustomExit = false;
            }
        }
        return c.None;
    }

    public static final c h(o0 o0Var, int i11) {
        m.c cVarJ;
        d1 nodes;
        int i12 = a.f70973a[o0Var.d0().ordinal()];
        if (i12 == 1 || i12 == 2) {
            return c.None;
        }
        if (i12 == 3) {
            return e(l(o0Var), i11);
        }
        if (i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = o0Var.getNode().getParent();
        n5.j0 j0VarQ = n5.k.q(o0Var);
        loop0: while (true) {
            if (j0VarQ == null) {
                cVarJ = null;
                break;
            }
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        cVarJ = parent;
                        b4.c cVar = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                break loop0;
                            }
                            if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i13 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i13++;
                                        if (i13 == 1) {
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
                                if (i13 == 1) {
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
        o0 o0Var2 = (o0) cVarJ;
        if (o0Var2 == null) {
            return c.None;
        }
        int i14 = a.f70973a[o0Var2.d0().ordinal()];
        if (i14 == 1) {
            return f(o0Var2, i11);
        }
        if (i14 == 2) {
            return c.Cancelled;
        }
        if (i14 == 3) {
            return h(o0Var2, i11);
        }
        if (i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        c cVarH = h(o0Var2, i11);
        c cVar2 = cVarH != c.None ? cVarH : null;
        return cVar2 == null ? f(o0Var2, i11) : cVar2;
    }

    public static final boolean i(o0 o0Var) {
        b4.c cVar;
        d1 nodes;
        d1 nodes2;
        s focusOwner = n5.k.r(o0Var).getFocusOwner();
        o0 o0VarM = focusOwner.m();
        l0 l0VarD0 = o0Var.d0();
        int i11 = 1;
        if (o0VarM == o0Var) {
            o0Var.f3(l0VarD0, l0VarD0);
            return true;
        }
        int i12 = 0;
        b4.c cVar2 = null;
        if (o4.i.isBypassUnfocusableComposeViewEnabled) {
            if ((o0VarM == null || o0VarM.getIsInteropViewHost()) && !o0Var.getIsInteropViewHost() && !k(o0Var, null, null, 3, null)) {
                return false;
            }
        } else if (o0VarM == null && !k(o0Var, null, null, 3, null)) {
            return false;
        }
        int i13 = WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        int i14 = 16;
        if (o0VarM != null) {
            cVar = new b4.c(new o0[16], 0);
            int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (!o0VarM.getNode().getIsAttached()) {
                k5.a.c("visitAncestors called on an unattached node");
            }
            m.c parent = o0VarM.getNode().getParent();
            n5.j0 j0VarQ = n5.k.q(o0VarM);
            while (j0VarQ != null) {
                if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                    while (parent != null) {
                        if ((parent.getKindSet() & iA) != 0) {
                            b4.c cVar3 = cVar2;
                            m.c cVarJ = parent;
                            while (cVarJ != null) {
                                int i15 = i13;
                                if (cVarJ instanceof o0) {
                                    cVar.b((o0) cVarJ);
                                } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                    m.c delegate = ((n5.m) cVarJ).getDelegate();
                                    int i16 = 0;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i16++;
                                            if (i16 == i11) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != null) {
                                                    cVar3.b(cVarJ);
                                                    cVarJ = null;
                                                }
                                                cVar3.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        i11 = 1;
                                    }
                                    if (i16 == i11) {
                                        i13 = i15;
                                    }
                                }
                                cVarJ = n5.k.j(cVar3);
                                i13 = i15;
                                i11 = 1;
                            }
                        }
                        parent = parent.getParent();
                        i13 = i13;
                        i11 = 1;
                        cVar2 = null;
                    }
                }
                int i17 = i13;
                j0VarQ = j0VarQ.C0();
                parent = (j0VarQ == null || (nodes2 = j0VarQ.getNodes()) == null) ? null : nodes2.getTail();
                i13 = i17;
                i11 = 1;
                cVar2 = null;
            }
        } else {
            cVar = null;
        }
        int i18 = i13;
        b4.c cVar4 = new b4.c(new o0[16], 0);
        int iA2 = h1.a(i18);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent2 = o0Var.getNode().getParent();
        n5.j0 j0VarQ2 = n5.k.q(o0Var);
        int i19 = 1;
        while (j0VarQ2 != null) {
            if ((j0VarQ2.getNodes().getHead().getAggregateChildKindSet() & iA2) != 0) {
                while (parent2 != null) {
                    if ((parent2.getKindSet() & iA2) != 0) {
                        m.c cVarJ2 = parent2;
                        b4.c cVar5 = null;
                        while (cVarJ2 != null) {
                            if (cVarJ2 instanceof o0) {
                                o0 o0Var2 = (o0) cVarJ2;
                                Boolean boolValueOf = cVar != null ? Boolean.valueOf(cVar.p(o0Var2)) : null;
                                if (boolValueOf == null || !boolValueOf.booleanValue()) {
                                    cVar4.b(o0Var2);
                                }
                                if (o0Var2 == o0VarM) {
                                    i19 = i12;
                                }
                            } else {
                                if ((cVarJ2.getKindSet() & iA2) != 0 && (cVarJ2 instanceof n5.m)) {
                                    m.c delegate2 = ((n5.m) cVarJ2).getDelegate();
                                    int i21 = i12;
                                    while (delegate2 != null) {
                                        if ((delegate2.getKindSet() & iA2) != 0) {
                                            i21++;
                                            if (i21 == 1) {
                                                cVarJ2 = delegate2;
                                            } else {
                                                if (cVar5 == null) {
                                                    cVar5 = new b4.c(new m.c[i14], 0);
                                                }
                                                if (cVarJ2 != null) {
                                                    cVar5.b(cVarJ2);
                                                    cVarJ2 = null;
                                                }
                                                cVar5.b(delegate2);
                                            }
                                        }
                                        delegate2 = delegate2.getChild();
                                        i14 = 16;
                                    }
                                    if (i21 == 1) {
                                    }
                                }
                                i12 = 0;
                                i14 = 16;
                            }
                            cVarJ2 = n5.k.j(cVar5);
                            i12 = 0;
                            i14 = 16;
                        }
                    }
                    parent2 = parent2.getParent();
                    i12 = 0;
                    i14 = 16;
                }
            }
            j0VarQ2 = j0VarQ2.C0();
            parent2 = (j0VarQ2 == null || (nodes = j0VarQ2.getNodes()) == null) ? null : nodes.getTail();
            i12 = 0;
            i14 = 16;
        }
        if (i19 != 0 && o0VarM != null && !c(o0VarM, false, true, 1, null)) {
            return false;
        }
        d(o0Var);
        if (o4.i.isOptimizedFocusEventDispatchEnabled && i19 != 0 && o0VarM != null) {
            o0VarM.f3(l0.Active, l0.Inactive);
        }
        if (cVar != null) {
            int size = cVar.getSize() - 1;
            Object[] objArr = cVar.content;
            if (size < objArr.length) {
                while (size >= 0) {
                    o0 o0Var3 = (o0) objArr[size];
                    if (focusOwner.m() != o0Var) {
                        return false;
                    }
                    o0Var3.f3(l0.ActiveParent, l0.Inactive);
                    size--;
                }
            }
        }
        int size2 = cVar4.getSize() - 1;
        Object[] objArr2 = cVar4.content;
        if (size2 < objArr2.length) {
            while (size2 >= 0) {
                o0 o0Var4 = (o0) objArr2[size2];
                if (focusOwner.m() != o0Var) {
                    return false;
                }
                o0Var4.f3(o0Var4 == o0VarM ? l0.Active : l0.Inactive, l0.ActiveParent);
                size2--;
            }
        }
        if (focusOwner.m() != o0Var) {
            return false;
        }
        o0Var.f3(l0VarD0, l0.Active);
        if (focusOwner.m() != o0Var) {
            return false;
        }
        if (!o4.i.isViewFocusFixEnabled || n5.k.q(o0Var).c0() != null) {
            return true;
        }
        j(o0Var, g.i(g.INSTANCE.e()), null);
        return true;
    }

    private static final boolean j(o0 o0Var, g gVar, u4.g gVar2) {
        return n5.k.r(o0Var).getFocusOwner().a(gVar, gVar2);
    }

    static /* synthetic */ boolean k(o0 o0Var, g gVar, u4.g gVar2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gVar = null;
        }
        if ((i11 & 2) != 0) {
            gVar2 = null;
        }
        return j(o0Var, gVar, gVar2);
    }

    private static final o0 l(o0 o0Var) {
        o0 o0VarF = r0.f(o0Var);
        if (o0VarF != null) {
            return o0VarF;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
