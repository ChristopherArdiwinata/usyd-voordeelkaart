package t4;

import android.os.Trace;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2398h;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.d1;
import n5.h1;
import n5.k1;
import n5.l1;
import n5.z0;
import o4.m;

/* JADX INFO: compiled from: FocusTargetNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001MBQ\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020$2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\rH\u0000¢\u0006\u0004\b'\u0010\u0019J\u001f\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\fH\u0000¢\u0006\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R(\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010-R\u0016\u00107\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010-R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010>\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b<\u0010-\u001a\u0004\b=\u0010/R*\u0010\b\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010H\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0013\u0010L\u001a\u0004\u0018\u00010I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lt4/o0;", "Ln5/h;", "Ln5/d0;", "Lt4/m0;", "Ln5/k1;", "Lm5/h;", "Lo4/m$c;", "Lt4/s0;", "focusability", "", "isInteropViewHost", "Lkotlin/Function2;", "Lt4/k0;", "Ll30/j0;", "onFocusChange", "Lkotlin/Function1;", "onDispatchEventsCompleted", "<init>", "(IZLz30/p;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lt4/g;", "focusDirection", "e3", "(I)Z", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "M0", "()V", "K2", "J2", "Ll5/a0;", "coordinates", "o", "(Ll5/a0;)V", "Lt4/v;", "g3", "()Lt4/v;", "relativeCoordinates", "Lu4/g;", "h3", "(Ll5/a0;)Lu4/g;", "m3", "previousState", "newState", "f3", "(Lt4/k0;Lt4/k0;)V", "p", "Z", "n3", "()Z", "q", "Lz30/p;", "r", "Lz30/l;", "x", "isProcessingCustomExit", "y", "isProcessingCustomEnter", "Lt4/l0;", "A", "Lt4/l0;", "committedFocusState", "B", "D2", "shouldAutoInvalidate", "value", "C", "I", "l3", "()I", "setFocusability-josRg5g", "(I)V", "k3", "()Lt4/l0;", "focusState", "Ll5/h;", "j3", "()Ll5/h;", "beyondBoundsLayoutParent", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 extends m.c implements n5.h, n5.d0, m0, k1, m5.h {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private l0 committedFocusState;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int focusability;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final boolean isInteropViewHost;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final z30.p<k0, k0, l30.j0> onFocusChange;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final z30.l<o0, l30.j0> onDispatchEventsCompleted;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessingCustomExit;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessingCustomEnter;

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f70967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f70968b;

        static {
            int[] iArr = new int[t4.c.values().length];
            try {
                iArr[t4.c.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t4.c.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t4.c.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t4.c.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f70967a = iArr;
            int[] iArr2 = new int[l0.values().length];
            try {
                iArr2[l0.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[l0.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[l0.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[l0.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f70968b = iArr2;
        }
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<v> f70969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o0 f70970c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(kotlin.jvm.internal.n0<v> n0Var, o0 o0Var) {
            super(0);
            this.f70969b = n0Var;
            this.f70970c = o0Var;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, t4.v] */
        public final void a() {
            this.f70969b.f45123a = this.f70970c.g3();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lt4/o0;", "it", "", "a", "(Lt4/o0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.l<o0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f70971b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i11) {
            super(1);
            this.f70971b = i11;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(o0 o0Var) {
            return Boolean.valueOf(o0Var.e3(this.f70971b));
        }
    }

    public /* synthetic */ o0(int i11, boolean z11, z30.p pVar, z30.l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, z11, pVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e3(int focusDirection) {
        int i11 = b.f70967a[q0.h(this, focusDirection).ordinal()];
        if (i11 == 1) {
            return q0.i(this);
        }
        if (i11 == 2) {
            return true;
        }
        if (i11 == 3 || i11 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ u4.g i3(o0 o0Var, InterfaceC2371a0 interfaceC2371a0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC2371a0 = null;
        }
        return o0Var.h3(interfaceC2371a0);
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // o4.m.c
    public void J2() {
        int i11 = b.f70968b[d0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            s focusOwner = n5.k.r(this).getFocusOwner();
            focusOwner.t(true, true, false, g.INSTANCE.c());
            if (this.isInteropViewHost) {
                focusOwner.a(null, null);
            }
            focusOwner.o();
        } else if (i11 == 3) {
            s focusOwner2 = n5.k.r(this).getFocusOwner();
            o0 o0VarB = r0.b(this);
            if (o0VarB != null && o0VarB.isInteropViewHost) {
                focusOwner2.a(null, null);
                focusOwner2.o();
            }
        } else if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        this.committedFocusState = null;
    }

    @Override // o4.m.c
    public void K2() {
        if (d0().a()) {
            n5.k.r(this).getFocusOwner().t(true, true, true, g.INSTANCE.c());
        }
    }

    @Override // n5.k1
    public void M0() {
        m3();
    }

    @Override // t4.m0
    public boolean P(int focusDirection) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zE3 = o4.i.isRequestFocusOnNonFocusableFocusTargetEnabled ? g3().getCanFocus() ? e3(focusDirection) : w0.k(this, focusDirection, new d(focusDirection)) : g3().getCanFocus() && e3(focusDirection);
            Trace.endSection();
            return zE3;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    public final void f3(k0 previousState, k0 newState) {
        d1 nodes;
        z30.p<k0, k0, l30.j0> pVar;
        s focusOwner = n5.k.r(this).getFocusOwner();
        o0 o0VarM = focusOwner.m();
        if (!kotlin.jvm.internal.s.e(previousState, newState) && (pVar = this.onFocusChange) != null) {
            pVar.invoke(previousState, newState);
        }
        int iA = h1.a(4096);
        int iA2 = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        m.c node = getNode();
        int i11 = iA | iA2;
        if (!getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c node2 = getNode();
        n5.j0 j0VarQ = n5.k.q(this);
        loop0: while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & i11) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i11) != 0) {
                        if (node2 != node && (node2.getKindSet() & iA2) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet() & iA) != 0) {
                            m.c cVarJ = node2;
                            b4.c cVar = null;
                            while (cVarJ != 0) {
                                if (cVarJ instanceof j) {
                                    j jVar = (j) cVarJ;
                                    if (o0VarM == focusOwner.m()) {
                                        jVar.F(newState);
                                    }
                                } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                    m.c delegate = ((n5.m) cVarJ).getDelegate();
                                    int i12 = 0;
                                    cVarJ = cVarJ;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != 0) {
                                                    cVar.b(cVarJ);
                                                    cVarJ = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarJ = cVarJ;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar);
                            }
                        }
                    }
                    node2 = node2.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            node2 = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        z30.l<o0, l30.j0> lVar = this.onDispatchEventsCompleted;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    public final v g3() {
        d1 nodes;
        x xVar = new x();
        xVar.j(s0.d(getFocusability(), this));
        int iA = h1.a(2048);
        int iA2 = h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        m.c node = getNode();
        int i11 = iA | iA2;
        if (!getNode().getIsAttached()) {
            k5.a.c("visitAncestors called on an unattached node");
        }
        m.c node2 = getNode();
        n5.j0 j0VarQ = n5.k.q(this);
        while (j0VarQ != null) {
            if ((j0VarQ.getNodes().getHead().getAggregateChildKindSet() & i11) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i11) != 0) {
                        if (node2 != node && (node2.getKindSet() & iA2) != 0) {
                            return xVar;
                        }
                        if ((node2.getKindSet() & iA) != 0) {
                            m.c cVarJ = node2;
                            b4.c cVar = null;
                            while (cVarJ != 0) {
                                if (cVarJ instanceof z) {
                                    ((z) cVarJ).j2(xVar);
                                } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof n5.m)) {
                                    m.c delegate = ((n5.m) cVarJ).getDelegate();
                                    int i12 = 0;
                                    cVarJ = cVarJ;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i12++;
                                            if (i12 == 1) {
                                                cVarJ = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new b4.c(new m.c[16], 0);
                                                }
                                                if (cVarJ != 0) {
                                                    cVar.b(cVarJ);
                                                    cVarJ = 0;
                                                }
                                                cVar.b(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarJ = cVarJ;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                cVarJ = n5.k.j(cVar);
                            }
                        }
                    }
                    node2 = node2.getParent();
                }
            }
            j0VarQ = j0VarQ.C0();
            node2 = (j0VarQ == null || (nodes = j0VarQ.getNodes()) == null) ? null : nodes.getTail();
        }
        return xVar;
    }

    public final u4.g h3(InterfaceC2371a0 relativeCoordinates) {
        u4.g gVarT;
        u4.g gVarE = g3().getFocusRect();
        return gVarE != v.INSTANCE.a() ? relativeCoordinates == null ? gVarE : gVarE.r(InterfaceC2371a0.Q(relativeCoordinates, n5.k.o(this), 0L, false, 6, null)) : (relativeCoordinates == null || (gVarT = relativeCoordinates.T(n5.k.o(this), false)) == null) ? u4.h.c(u4.e.INSTANCE.c(), l6.t.e(n5.k.o(this).b())) : gVarT;
    }

    public final InterfaceC2398h j3() {
        return n5.k.f(this);
    }

    @Override // t4.m0
    /* JADX INFO: renamed from: k3, reason: merged with bridge method [inline-methods] */
    public l0 d0() {
        d1 nodes;
        if (!getIsAttached()) {
            return l0.Inactive;
        }
        s focusOwner = n5.k.r(this).getFocusOwner();
        o0 o0VarM = focusOwner.m();
        if (o0VarM == null) {
            return l0.Inactive;
        }
        if (this == o0VarM) {
            return focusOwner.r() ? l0.Captured : l0.Active;
        }
        if (o0VarM.getIsAttached()) {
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
                            m.c cVarJ = parent;
                            b4.c cVar = null;
                            while (cVarJ != null) {
                                if (cVarJ instanceof o0) {
                                    if (this == ((o0) cVarJ)) {
                                        return l0.ActiveParent;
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
        }
        return l0.Inactive;
    }

    /* JADX INFO: renamed from: l3, reason: from getter */
    public int getFocusability() {
        return this.focusability;
    }

    public final void m3() {
        v vVar;
        int i11 = b.f70968b[d0().ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3 && i11 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        l1.a(this, new c(n0Var, this));
        T t11 = n0Var.f45123a;
        if (t11 == 0) {
            kotlin.jvm.internal.s.y("focusProperties");
            vVar = null;
        } else {
            vVar = (v) t11;
        }
        if (vVar.getCanFocus()) {
            return;
        }
        n5.k.r(this).getFocusOwner().C(true);
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public final boolean getIsInteropViewHost() {
        return this.isInteropViewHost;
    }

    @Override // n5.d0
    public void o(InterfaceC2371a0 coordinates) {
        if (o4.i.isInitialFocusOnFocusableAvailable) {
            n5.k.r(getNode()).getFocusOwner().b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private o0(int i11, boolean z11, z30.p<? super k0, ? super k0, l30.j0> pVar, z30.l<? super o0, l30.j0> lVar) {
        this.isInteropViewHost = z11;
        this.onFocusChange = pVar;
        this.onDispatchEventsCompleted = lVar;
        this.focusability = i11;
    }

    public /* synthetic */ o0(int i11, boolean z11, z30.p pVar, z30.l lVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? s0.INSTANCE.a() : i11, (i12 & 2) != 0 ? false : z11, (i12 & 4) != 0 ? null : pVar, (i12 & 8) != 0 ? null : lVar, null);
    }

    /* JADX INFO: compiled from: FocusTargetNode.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lt4/o0$a;", "Ln5/z0;", "Lt4/o0;", "<init>", "()V", "c", "()Lt4/o0;", "node", "Ll30/j0;", "g", "(Lt4/o0;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends z0<o0> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f70966d = new a();

        private a() {
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public o0 a() {
            return new o0(0, false, null, null, 15, null);
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return 1739042953;
        }

        @Override // n5.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(o0 node) {
        }
    }
}
