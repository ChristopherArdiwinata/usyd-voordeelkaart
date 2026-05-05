package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import n5.j0;
import n5.q1;
import n5.y1;

/* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010\"\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b\"\u0010\u001dJ\u001f\u0010#\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b#\u0010\u001dJ\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\t¢\u0006\u0004\b$\u0010\u001dJ\u0015\u0010%\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b%\u0010\u0005J\u001f\u0010(\u001a\u00020\t2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\r¢\u0006\u0004\b*\u0010\u0011J\u001d\u0010+\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\r2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b1\u0010\u0018J\u0017\u00103\u001a\u00020\r2\b\b\u0002\u00102\u001a\u00020\t¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b5\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010A\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u00104R\u0016\u0010B\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010=R\u0014\u0010E\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020-0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010N\u001a\u00020J2\u0006\u0010K\u001a\u00020J8F@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\bL\u0010MR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020O0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010HR\u0018\u0010R\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010QR\u0016\u0010U\u001a\u0004\u0018\u00010S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0018\u0010X\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0018\u0010Z\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010WR\u0018\u0010\\\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010WR\u0018\u0010^\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010WR\u0018\u0010`\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010WR\u0011\u0010b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\ba\u0010?R\u0011\u0010d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bc\u0010?R$\u0010f\u001a\u0004\u0018\u00010e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006l"}, d2 = {"Ln5/v0;", "", "Ln5/j0;", "root", "<init>", "(Ln5/j0;)V", "layoutNode", "Ll6/c;", "constraints", "", "g", "(Ln5/j0;Ll6/c;)Z", "h", "Ll30/j0;", m20.a.f49006c, "j", "d", "()V", "affectsLookahead", "relayoutNeeded", "C", "(Ln5/j0;ZZ)Z", "i", "E", "(Ln5/j0;Z)V", "node", "A", "l", "y", "(Ln5/j0;Z)Z", "M", "(J)V", "forced", "G", "J", "F", "I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lkotlin/Function0;", "onLayout", "v", "(Lz30/a;)Z", "x", "w", "(Ln5/j0;J)V", "Ln5/q1$b;", "listener", "B", "(Ln5/q1$b;)V", "k", "forceDispatch", "e", "(Z)V", "z", "a", "Ln5/j0;", "Ln5/p;", "b", "Ln5/p;", "relayoutNodes", "c", "Z", "o", "()Z", "setDuringMeasureLayout$ui", "duringMeasureLayout", "duringFullMeasureLayoutPass", "Ln5/n1;", "Ln5/n1;", "onPositionedDispatcher", "Lb4/c;", "f", "Lb4/c;", "onLayoutCompletedListeners", "", "value", "s", "()J", "measureIteration", "Ln5/v0$a;", "postponedMeasureRequests", "Ll6/c;", "rootConstraints", "Ln5/q0;", "Ln5/q0;", "consistencyChecker", "u", "(Ln5/j0;)Z", "remeasureCanAffectParentSize", "t", "measuredByPlacedParent", "n", "canAffectPlacedParent", "m", "canAffectParentInLookahead", "r", "lookaheadRemeasureCanAffectParentSize", "p", "hasPendingMeasureOrLayout", "q", "hasPendingOnPositionedCallbacks", "Ln5/y1$a;", "uncaughtExceptionHandler", "Ln5/y1$a;", "getUncaughtExceptionHandler$ui", "()Ln5/y1$a;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "(Ln5/y1$a;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 root;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p relayoutNodes;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean duringMeasureLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean duringFullMeasureLayoutPass;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n1 onPositionedDispatcher;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b4.c<q1.b> onLayoutCompletedListeners;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private long measureIteration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b4.c<a> postponedMeasureRequests;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private l6.c rootConstraints;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final q0 consistencyChecker;

    /* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Ln5/v0$a;", "", "Ln5/j0;", "node", "", "isLookahead", "isForced", "<init>", "(Ln5/j0;ZZ)V", "a", "Ln5/j0;", "()Ln5/j0;", "b", "Z", "c", "()Z", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final j0 node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean isLookahead;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean isForced;

        public a(j0 j0Var, boolean z11, boolean z12) {
            this.node = j0Var;
            this.isLookahead = z11;
            this.isForced = z12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final j0 getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsForced() {
            return this.isForced;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsLookahead() {
            return this.isLookahead;
        }
    }

    /* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51414a;

        static {
            int[] iArr = new int[j0.e.values().length];
            try {
                iArr[j0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j0.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[j0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[j0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f51414a = iArr;
        }
    }

    public v0(j0 j0Var) {
        this.root = j0Var;
        q1.Companion companion = q1.INSTANCE;
        p pVar = new p(companion.a());
        this.relayoutNodes = pVar;
        this.onPositionedDispatcher = new n1();
        this.onLayoutCompletedListeners = new b4.c<>(new q1.b[16], 0);
        this.measureIteration = 1L;
        b4.c<a> cVar = new b4.c<>(new a[16], 0);
        this.postponedMeasureRequests = cVar;
        this.consistencyChecker = companion.a() ? new q0(j0Var, pVar, cVar.g()) : null;
    }

    private final void A(j0 node, boolean affectsLookahead) {
        if (y(node, affectsLookahead)) {
            C(node, affectsLookahead, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean C(j0 layoutNode, boolean affectsLookahead, boolean relayoutNeeded) {
        l6.c cVar;
        boolean zG;
        j0 j0VarC0;
        if (layoutNode.getIsDeactivated()) {
            return false;
        }
        if (!layoutNode.F() && !layoutNode.X0() && !n(layoutNode) && !kotlin.jvm.internal.s.e(layoutNode.Y0(), Boolean.TRUE) && !m(layoutNode) && !layoutNode.M()) {
            return false;
        }
        if (layoutNode == this.root) {
            cVar = this.rootConstraints;
            kotlin.jvm.internal.s.f(cVar);
        } else {
            cVar = null;
        }
        if (affectsLookahead) {
            zG = layoutNode.l0() ? g(layoutNode, cVar) : false;
            if (relayoutNeeded && ((zG || layoutNode.k0()) && kotlin.jvm.internal.s.e(layoutNode.Y0(), Boolean.TRUE))) {
                layoutNode.c1();
            }
        } else {
            boolean zH = layoutNode.q0() ? h(layoutNode, cVar) : false;
            if (relayoutNeeded && layoutNode.i0() && (layoutNode == this.root || ((j0VarC0 = layoutNode.C0()) != null && j0VarC0.F() && layoutNode.X0()))) {
                if (layoutNode == this.root) {
                    layoutNode.v1(0, 0);
                } else {
                    layoutNode.B1();
                }
                this.onPositionedDispatcher.d(layoutNode);
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
            }
            zG = zH;
        }
        i();
        return zG;
    }

    private final void D(j0 layoutNode) {
        b4.c<j0> cVarK0 = layoutNode.K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (u(j0Var)) {
                if (p0.a(j0Var)) {
                    E(j0Var, true);
                } else {
                    D(j0Var);
                }
            }
        }
    }

    private final void E(j0 layoutNode, boolean affectsLookahead) {
        l6.c cVar;
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (layoutNode == this.root) {
            cVar = this.rootConstraints;
            kotlin.jvm.internal.s.f(cVar);
        } else {
            cVar = null;
        }
        if (affectsLookahead) {
            g(layoutNode, cVar);
        } else {
            h(layoutNode, cVar);
        }
    }

    public static /* synthetic */ boolean K(v0 v0Var, j0 j0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return v0Var.J(j0Var, z11);
    }

    private final void d() {
        b4.c<q1.b> cVar = this.onLayoutCompletedListeners;
        q1.b[] bVarArr = cVar.content;
        int iL = cVar.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            bVarArr[i11].m();
        }
        this.onLayoutCompletedListeners.h();
    }

    public static /* synthetic */ void f(v0 v0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        v0Var.e(z11);
    }

    private final boolean g(j0 layoutNode, l6.c constraints) {
        if (layoutNode.getLookaheadRoot() == null) {
            return false;
        }
        boolean zA1 = constraints != null ? layoutNode.a1(constraints) : j0.b1(layoutNode, null, 1, null);
        j0 j0VarC0 = layoutNode.C0();
        if (zA1 && j0VarC0 != null) {
            if (j0VarC0.getLookaheadRoot() == null) {
                j0.K1(j0VarC0, false, false, false, 3, null);
                return zA1;
            }
            if (layoutNode.t0() == j0.g.InMeasureBlock) {
                j0.G1(j0VarC0, false, false, false, 3, null);
                return zA1;
            }
            if (layoutNode.t0() == j0.g.InLayoutBlock) {
                j0.E1(j0VarC0, false, 1, null);
            }
        }
        return zA1;
    }

    private final boolean h(j0 layoutNode, l6.c constraints) {
        boolean zX1 = constraints != null ? layoutNode.x1(constraints) : j0.y1(layoutNode, null, 1, null);
        j0 j0VarC0 = layoutNode.C0();
        if (zX1 && j0VarC0 != null) {
            if (layoutNode.s0() == j0.g.InMeasureBlock) {
                j0.K1(j0VarC0, false, false, false, 3, null);
                return zX1;
            }
            if (layoutNode.s0() == j0.g.InLayoutBlock) {
                j0.I1(j0VarC0, false, 1, null);
            }
        }
        return zX1;
    }

    private final void i() {
        if (this.postponedMeasureRequests.getSize() != 0) {
            b4.c<a> cVar = this.postponedMeasureRequests;
            a[] aVarArr = cVar.content;
            int iL = cVar.getSize();
            for (int i11 = 0; i11 < iL; i11++) {
                a aVar = aVarArr[i11];
                if (aVar.getNode().d()) {
                    if (aVar.getIsLookahead()) {
                        j0.G1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                    } else {
                        j0.K1(aVar.getNode(), aVar.getIsForced(), false, false, 2, null);
                    }
                }
            }
            this.postponedMeasureRequests.h();
        }
    }

    private final void j(j0 layoutNode) {
        b4.c<j0> cVarK0 = layoutNode.K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (kotlin.jvm.internal.s.e(j0Var.Y0(), Boolean.TRUE) && !j0Var.getIsDeactivated()) {
                if (this.relayoutNodes.f(j0Var, true)) {
                    j0Var.c1();
                }
                j(j0Var);
            }
        }
    }

    private final void l(j0 layoutNode, boolean affectsLookahead) {
        b4.c<j0> cVarK0 = layoutNode.K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if ((!affectsLookahead && u(j0Var)) || (affectsLookahead && r(j0Var))) {
                if (p0.a(j0Var) && !affectsLookahead) {
                    if (j0Var.l0() && this.relayoutNodes.f(j0Var, true)) {
                        C(j0Var, true, false);
                    } else {
                        k(j0Var, true);
                    }
                }
                A(j0Var, affectsLookahead);
                if (!y(j0Var, affectsLookahead)) {
                    l(j0Var, affectsLookahead);
                }
            }
        }
        A(layoutNode, affectsLookahead);
    }

    private final boolean m(j0 j0Var) {
        n5.b bVarO;
        n5.a aVarL;
        if (j0Var.l0()) {
            return (j0Var.t0() == j0.g.NotUsed && ((bVarO = j0Var.getLayoutDelegate().o()) == null || (aVarL = bVarO.getAlignmentLines()) == null || !aVarL.k())) ? false : true;
        }
        return false;
    }

    private final boolean n(j0 j0Var) {
        return j0Var.q0() && t(j0Var);
    }

    private final boolean r(j0 j0Var) {
        n5.b bVarO;
        n5.a aVarL;
        return j0Var.t0() == j0.g.InMeasureBlock || !((bVarO = j0Var.getLayoutDelegate().o()) == null || (aVarL = bVarO.getAlignmentLines()) == null || !aVarL.k());
    }

    private final boolean t(j0 j0Var) {
        do {
            if (j0Var.s0() == j0.g.NotUsed && !j0Var.getLayoutDelegate().b().getAlignmentLines().k()) {
                j0 j0VarC0 = j0Var.C0();
                if ((j0VarC0 != null ? j0VarC0.j0() : null) != j0.e.Measuring) {
                    return false;
                }
            }
            j0Var = j0Var.C0();
            if (j0Var == null) {
                return false;
            }
        } while (!j0Var.F());
        return true;
    }

    private final boolean u(j0 j0Var) {
        return j0Var.s0() == j0.g.InMeasureBlock || j0Var.getLayoutDelegate().b().getAlignmentLines().k();
    }

    private final boolean y(j0 j0Var, boolean z11) {
        return z11 ? j0Var.l0() : j0Var.q0();
    }

    public final void B(q1.b listener) {
        this.onLayoutCompletedListeners.b(listener);
    }

    public final boolean F(j0 layoutNode, boolean forced) {
        int i11 = b.f51414a[layoutNode.j0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4 && i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((layoutNode.l0() || layoutNode.k0()) && !forced) {
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
                return false;
            }
            layoutNode.e1();
            layoutNode.d1();
            if (layoutNode.getIsDeactivated()) {
                return false;
            }
            j0 j0VarC0 = layoutNode.C0();
            if (kotlin.jvm.internal.s.e(layoutNode.Y0(), Boolean.TRUE) && ((j0VarC0 == null || !j0VarC0.l0()) && (j0VarC0 == null || !j0VarC0.k0()))) {
                this.relayoutNodes.d(layoutNode, b0.LookaheadPlacement);
            } else if (layoutNode.F() && ((j0VarC0 == null || !j0VarC0.i0()) && (j0VarC0 == null || !j0VarC0.q0()))) {
                this.relayoutNodes.d(layoutNode, b0.Placement);
            }
            return !this.duringFullMeasureLayoutPass;
        }
        q0 q0Var2 = this.consistencyChecker;
        if (q0Var2 != null) {
            q0Var2.a();
        }
        return false;
    }

    public final boolean G(j0 layoutNode, boolean forced) {
        j0 j0VarC0;
        j0 j0VarC02;
        if (!(layoutNode.getLookaheadRoot() != null)) {
            k5.a.c("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i11 = b.f51414a[layoutNode.j0().ordinal()];
        if (i11 != 1) {
            if (i11 != 2 && i11 != 3 && i11 != 4) {
                if (i11 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.l0() && !forced) {
                    return false;
                }
                layoutNode.f1();
                layoutNode.g1();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if ((kotlin.jvm.internal.s.e(layoutNode.Y0(), Boolean.TRUE) || m(layoutNode)) && ((j0VarC0 = layoutNode.C0()) == null || !j0VarC0.l0())) {
                    this.relayoutNodes.d(layoutNode, b0.LookaheadMeasurement);
                } else if ((layoutNode.F() || n(layoutNode)) && ((j0VarC02 = layoutNode.C0()) == null || !j0VarC02.q0())) {
                    this.relayoutNodes.d(layoutNode, b0.Measurement);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.b(new a(layoutNode, true, forced));
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
        }
        return false;
    }

    public final void H(j0 layoutNode) {
        this.onPositionedDispatcher.d(layoutNode);
    }

    public final boolean I(j0 layoutNode, boolean forced) {
        int i11 = b.f51414a[layoutNode.j0().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4) {
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
            return false;
        }
        if (i11 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        j0 j0VarC0 = layoutNode.C0();
        boolean z11 = j0VarC0 == null || j0VarC0.F();
        if (!forced && (layoutNode.q0() || (layoutNode.i0() && layoutNode.F() == z11 && layoutNode.F() == layoutNode.X0()))) {
            q0 q0Var2 = this.consistencyChecker;
            if (q0Var2 != null) {
                q0Var2.a();
            }
            return false;
        }
        layoutNode.d1();
        if (!layoutNode.getIsDeactivated() && layoutNode.X0() && z11) {
            if ((j0VarC0 == null || !j0VarC0.i0()) && (j0VarC0 == null || !j0VarC0.q0())) {
                this.relayoutNodes.d(layoutNode, b0.Placement);
            }
            if (!this.duringFullMeasureLayoutPass) {
                return true;
            }
        }
        return false;
    }

    public final boolean J(j0 layoutNode, boolean forced) {
        int i11 = b.f51414a[layoutNode.j0().ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3 && i11 != 4) {
                if (i11 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (layoutNode.q0() && !forced) {
                    return false;
                }
                layoutNode.g1();
                if (layoutNode.getIsDeactivated()) {
                    return false;
                }
                if (!layoutNode.F() && !n(layoutNode)) {
                    return false;
                }
                j0 j0VarC0 = layoutNode.C0();
                if (j0VarC0 == null || !j0VarC0.q0()) {
                    this.relayoutNodes.d(layoutNode, b0.Measurement);
                }
                return !this.duringFullMeasureLayoutPass;
            }
            this.postponedMeasureRequests.b(new a(layoutNode, false, forced));
            q0 q0Var = this.consistencyChecker;
            if (q0Var != null) {
                q0Var.a();
            }
        }
        return false;
    }

    public final void M(long constraints) {
        l6.c cVar = this.rootConstraints;
        if (cVar == null ? false : l6.c.f(cVar.getValue(), constraints)) {
            return;
        }
        if (this.duringMeasureLayout) {
            k5.a.a("updateRootConstraints called while measuring");
        }
        this.rootConstraints = l6.c.a(constraints);
        if (this.root.getLookaheadRoot() != null) {
            this.root.f1();
        }
        this.root.g1();
        p pVar = this.relayoutNodes;
        j0 j0Var = this.root;
        pVar.d(j0Var, j0Var.getLookaheadRoot() != null ? b0.LookaheadMeasurement : b0.Measurement);
    }

    public final void e(boolean forceDispatch) {
        if (forceDispatch) {
            this.onPositionedDispatcher.e(this.root);
        }
        if (this.onPositionedDispatcher.c()) {
            this.onPositionedDispatcher.a();
        }
    }

    public final void k(j0 layoutNode, boolean affectsLookahead) {
        if (!this.duringMeasureLayout) {
            k5.a.c("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (y(layoutNode, affectsLookahead)) {
            k5.a.a("node not yet measured");
        }
        l(layoutNode, affectsLookahead);
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getDuringMeasureLayout() {
        return this.duringMeasureLayout;
    }

    public final boolean p() {
        return this.relayoutNodes.i();
    }

    public final boolean q() {
        return this.onPositionedDispatcher.c();
    }

    public final long s() {
        if (!this.duringMeasureLayout) {
            k5.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return this.measureIteration;
    }

    public final boolean v(z30.a<l30.j0> onLayout) {
        boolean z11;
        j0 j0VarD;
        boolean z12;
        boolean z13;
        if (!this.root.d()) {
            k5.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.F()) {
            k5.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            k5.a.a("performMeasureAndLayout called during measure layout");
        }
        boolean z14 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                if (this.relayoutNodes.i()) {
                    p pVar = this.relayoutNodes;
                    z11 = false;
                    while (true) {
                        if (!pVar.lookaheadAndAncestorMeasureSet.c()) {
                            j0VarD = pVar.lookaheadAndAncestorMeasureSet.d();
                            z13 = j0VarD.getLookaheadRoot() != null;
                            z12 = false;
                        } else if (!pVar.lookaheadAndAncestorPlaceSet.c()) {
                            j0VarD = pVar.lookaheadAndAncestorPlaceSet.d();
                            z13 = j0VarD.getLookaheadRoot() != null;
                            z12 = true;
                        } else {
                            if (pVar.approachSet.c()) {
                                break;
                            }
                            j0VarD = pVar.approachSet.d();
                            z12 = true;
                            z13 = false;
                        }
                        boolean zC = C(j0VarD, z13, z12);
                        if (!z12) {
                            if (j0VarD.k0()) {
                                this.relayoutNodes.d(j0VarD, b0.LookaheadPlacement);
                            }
                            if (j0VarD.i0()) {
                                this.relayoutNodes.d(j0VarD, b0.Placement);
                            }
                        }
                        if (j0VarD == this.root && zC) {
                            z11 = true;
                        }
                    }
                    if (onLayout != null) {
                        onLayout.invoke();
                    }
                } else {
                    z11 = false;
                }
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
                z14 = z11;
            } finally {
            }
        }
        d();
        return z14;
    }

    public final void w(j0 layoutNode, long constraints) {
        if (layoutNode.getIsDeactivated()) {
            return;
        }
        if (kotlin.jvm.internal.s.e(layoutNode, this.root)) {
            k5.a.a("measureAndLayout called on root");
        }
        if (!this.root.d()) {
            k5.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!this.root.F()) {
            k5.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            k5.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                this.relayoutNodes.j(layoutNode);
                if (g(layoutNode, l6.c.a(constraints)) || layoutNode.k0()) {
                    if (kotlin.jvm.internal.s.e(layoutNode.Y0(), Boolean.TRUE)) {
                        layoutNode.c1();
                    }
                }
                j(layoutNode);
                h(layoutNode, l6.c.a(constraints));
                if (layoutNode.i0() && layoutNode.F()) {
                    layoutNode.B1();
                    this.onPositionedDispatcher.d(layoutNode);
                }
                i();
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                q0 q0Var = this.consistencyChecker;
                if (q0Var != null) {
                    q0Var.a();
                }
            } finally {
            }
        }
        d();
    }

    public final void x() {
        if (this.relayoutNodes.i()) {
            if (!this.root.d()) {
                k5.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!this.root.F()) {
                k5.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                k5.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (this.relayoutNodes.g()) {
                        if (this.root.getLookaheadRoot() != null) {
                            E(this.root, true);
                        } else {
                            D(this.root);
                        }
                    }
                    E(this.root, false);
                    this.duringMeasureLayout = false;
                    this.duringFullMeasureLayoutPass = false;
                    q0 q0Var = this.consistencyChecker;
                    if (q0Var != null) {
                        q0Var.a();
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        this.duringMeasureLayout = false;
                        this.duringFullMeasureLayoutPass = false;
                        throw th3;
                    }
                }
            }
        }
    }

    public final void z(j0 node) {
        this.relayoutNodes.j(node);
        this.onPositionedDispatcher.f(node);
    }

    public final void L(y1.a aVar) {
    }
}
