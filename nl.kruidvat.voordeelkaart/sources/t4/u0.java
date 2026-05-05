package t4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.InterfaceC2398h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.d1;
import n5.h1;
import o4.m;
import t4.g;

/* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\u001a/\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\t\u001a7\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\r\u001a'\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\t\u001a'\u0010\u0010\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\t\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lt4/o0;", "Lt4/g;", "direction", "Lkotlin/Function1;", "", "onFound", "f", "(Lt4/o0;ILz30/l;)Z", "c", "(Lt4/o0;Lz30/l;)Z", "b", "focusedItem", "d", "(Lt4/o0;Lt4/o0;ILz30/l;)Z", "i", "h", "g", "e", "(Lt4/o0;)Z", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {

    /* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71001a;

        static {
            int[] iArr = new int[l0.values().length];
            try {
                iArr[l0.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f71001a = iArr;
        }
    }

    /* JADX INFO: compiled from: OneDimensionalFocusSearch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/h$a;", "", "a", "(Ll5/h$a;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<InterfaceC2398h.a, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o0 f71002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0 f71003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o0 f71004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f71005e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ z30.l<o0, Boolean> f71006f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(o0 o0Var, o0 o0Var2, o0 o0Var3, int i11, z30.l<? super o0, Boolean> lVar) {
            super(1);
            this.f71002b = o0Var;
            this.f71003c = o0Var2;
            this.f71004d = o0Var3;
            this.f71005e = i11;
            this.f71006f = lVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC2398h.a aVar) {
            if (this.f71002b != n5.k.r(this.f71003c).getFocusOwner().m()) {
                return Boolean.TRUE;
            }
            boolean zI = u0.i(this.f71003c, this.f71004d, this.f71005e, this.f71006f);
            Boolean boolValueOf = Boolean.valueOf(zI);
            if (zI || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final boolean b(o0 o0Var, z30.l<? super o0, Boolean> lVar) {
        l0 l0VarD0 = o0Var.d0();
        int[] iArr = a.f71001a;
        int i11 = iArr[l0VarD0.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return g(o0Var, lVar);
            }
            if (i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (!g(o0Var, lVar)) {
                if (!(o0Var.g3().getCanFocus() ? lVar.invoke(o0Var).booleanValue() : false)) {
                    return false;
                }
            }
            return true;
        }
        o0 o0VarF = r0.f(o0Var);
        if (o0VarF == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[o0VarF.d0().ordinal()];
        if (i12 == 1) {
            return b(o0VarF, lVar) || d(o0Var, o0VarF, g.INSTANCE.f(), lVar) || (o0VarF.g3().getCanFocus() && lVar.invoke(o0VarF).booleanValue());
        }
        if (i12 == 2 || i12 == 3) {
            return d(o0Var, o0VarF, g.INSTANCE.f(), lVar);
        }
        if (i12 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    private static final boolean c(o0 o0Var, z30.l<? super o0, Boolean> lVar) {
        int i11 = a.f71001a[o0Var.d0().ordinal()];
        if (i11 == 1) {
            o0 o0VarF = r0.f(o0Var);
            if (o0VarF != null) {
                return c(o0VarF, lVar) || d(o0Var, o0VarF, g.INSTANCE.e(), lVar);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i11 == 2 || i11 == 3) {
            return h(o0Var, lVar);
        }
        if (i11 == 4) {
            return o0Var.g3().getCanFocus() ? lVar.invoke(o0Var).booleanValue() : h(o0Var, lVar);
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final boolean d(o0 o0Var, o0 o0Var2, int i11, z30.l<? super o0, Boolean> lVar) {
        if (i(o0Var, o0Var2, i11, lVar)) {
            return true;
        }
        Boolean bool = (Boolean) t4.a.a(o0Var, i11, new b(n5.k.r(o0Var).getFocusOwner().m(), o0Var, o0Var2, i11, lVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static final boolean e(o0 o0Var) {
        m.c cVar;
        d1 nodes;
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c parent = o0Var.getNode().getParent();
        n5.j0 j0VarQ = n5.k.q(o0Var);
        loop0: while (true) {
            cVar = null;
            if (j0VarQ == null) {
                break;
            }
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        m.c cVarJ = parent;
                        b4.c cVar2 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                cVar = cVarJ;
                                break loop0;
                            }
                            if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = delegate;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != null) {
                                                cVar2.b(cVarJ);
                                                cVarJ = null;
                                            }
                                            cVar2.b(delegate);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar2);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            parent = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return cVar == null;
    }

    public static final boolean f(o0 o0Var, int i11, z30.l<? super o0, Boolean> lVar) {
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.e())) {
            return c(o0Var, lVar);
        }
        if (g.l(i11, companion.f())) {
            return b(o0Var, lVar);
        }
        throw new IllegalStateException("This function should only be used for 1-D focus search");
    }

    private static final boolean g(o0 o0Var, z30.l<? super o0, Boolean> lVar) {
        b4.c cVar = new b4.c(new o0[16], 0);
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar2 = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar2, o0Var.getNode(), false);
        } else {
            cVar2.b(child);
        }
        while (cVar2.getSize() != 0) {
            m.c cVarJ = (m.c) cVar2.r(cVar2.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar2, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                cVar.b((o0) cVarJ);
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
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
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
        cVar.z(t0.f71000a);
        int size = cVar.getSize() - 1;
        Object[] objArr = cVar.content;
        if (size < objArr.length) {
            while (size >= 0) {
                o0 o0Var2 = (o0) objArr[size];
                if (r0.g(o0Var2) && b(o0Var2, lVar)) {
                    return true;
                }
                size--;
            }
        }
        return false;
    }

    private static final boolean h(o0 o0Var, z30.l<? super o0, Boolean> lVar) {
        b4.c cVar = new b4.c(new o0[16], 0);
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar2 = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar2, o0Var.getNode(), false);
        } else {
            cVar2.b(child);
        }
        while (cVar2.getSize() != 0) {
            m.c cVarJ = (m.c) cVar2.r(cVar2.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar2, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                cVar.b((o0) cVarJ);
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i11 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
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
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
        cVar.z(t0.f71000a);
        Object[] objArr = cVar.content;
        int size = cVar.getSize();
        for (int i12 = 0; i12 < size; i12++) {
            o0 o0Var2 = (o0) objArr[i12];
            if (r0.g(o0Var2) && c(o0Var2, lVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(o0 o0Var, o0 o0Var2, int i11, z30.l<? super o0, Boolean> lVar) {
        if (o0Var.d0() != l0.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        b4.c cVar = new b4.c(new o0[16], 0);
        int iA = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        if (!o0Var.getNode().getIsAttached()) {
            k5.a.c("visitChildren called on an unattached node");
        }
        b4.c cVar2 = new b4.c(new m.c[16], 0);
        m.c child = o0Var.getNode().getChild();
        if (child == null) {
            n5.k.c(cVar2, o0Var.getNode(), false);
        } else {
            cVar2.b(child);
        }
        while (cVar2.getSize() != 0) {
            m.c cVarJ = (m.c) cVar2.r(cVar2.getSize() - 1);
            if ((cVarJ.getAggregateChildKindSet() & iA) == 0) {
                n5.k.c(cVar2, cVarJ, false);
            } else {
                while (true) {
                    if (cVarJ == null) {
                        break;
                    }
                    if ((cVarJ.getKindSet() & iA) != 0) {
                        b4.c cVar3 = null;
                        while (cVarJ != null) {
                            if (cVarJ instanceof o0) {
                                cVar.b((o0) cVarJ);
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                int i12 = 0;
                                for (m.c delegate = ((n5.m) cVarJ).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarJ = n5.k.j(cVar3);
                        }
                    } else {
                        cVarJ = cVarJ.getChild();
                    }
                }
            }
        }
        cVar.z(t0.f71000a);
        g.Companion companion = g.INSTANCE;
        if (g.l(i11, companion.e())) {
            f40.g gVarW = f40.k.w(0, cVar.getSize());
            int first = gVarW.getFirst();
            int last = gVarW.getLast();
            if (first <= last) {
                boolean z11 = false;
                while (true) {
                    if (z11) {
                        o0 o0Var3 = (o0) cVar.content[first];
                        if (r0.g(o0Var3) && c(o0Var3, lVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.s.e(cVar.content[first], o0Var2)) {
                        z11 = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!g.l(i11, companion.f())) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            f40.g gVarW2 = f40.k.w(0, cVar.getSize());
            int first2 = gVarW2.getFirst();
            int last2 = gVarW2.getLast();
            if (first2 <= last2) {
                boolean z12 = false;
                while (true) {
                    if (z12) {
                        o0 o0Var4 = (o0) cVar.content[last2];
                        if (r0.g(o0Var4) && b(o0Var4, lVar)) {
                            return true;
                        }
                    }
                    if (kotlin.jvm.internal.s.e(cVar.content[last2], o0Var2)) {
                        z12 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (g.l(i11, g.INSTANCE.e()) || !o0Var.g3().getCanFocus() || e(o0Var)) {
            return false;
        }
        return lVar.invoke(o0Var).booleanValue();
    }
}
