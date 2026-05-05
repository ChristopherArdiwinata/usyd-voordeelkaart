package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.C2394g;
import kotlin.InterfaceC2381c2;
import kotlin.InterfaceC2386e;
import kotlin.InterfaceC2458w0;
import kotlin.Metadata;
import o4.m;
import v4.d3;
import v4.o3;
import v4.p3;

/* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 Q2\u00020\u0001:\u0002RSB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J5\u0010$\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\b\u0018\u00010!H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b-\u0010.R*\u00106\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010=\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010E\u001a\u0004\u0018\u00010>2\b\u0010/\u001a\u0004\u0018\u00010>8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0011\u0010P\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\bN\u0010O¨\u0006T"}, d2 = {"Ln5/f0;", "Ln5/f1;", "Ln5/j0;", "layoutNode", "Ln5/e0;", "measureNode", "<init>", "(Ln5/j0;Ln5/e0;)V", "Ll30/j0;", "d4", "()V", "G2", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "Ll6/o;", "position", "", "zIndex", "Ly4/c;", "layer", "a1", "(JFLy4/c;)V", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "c1", "(JFLz30/l;)V", "Ll5/a;", "alignmentLine", "k1", "(Ll5/a;)I", "Lv4/l1;", "canvas", "graphicsLayer", "x3", "(Lv4/l1;Ly4/c;)V", "value", "j2", "Ln5/e0;", "a4", "()Ln5/e0;", "e4", "(Ln5/e0;)V", "layoutModifierNode", "k2", "Ll6/c;", "b4", "()Ll6/c;", "f4", "(Ll6/c;)V", "lookaheadConstraints", "Ln5/t0;", "l2", "Ln5/t0;", "T2", "()Ln5/t0;", "g4", "(Ln5/t0;)V", "lookaheadDelegate", "Ll5/g;", "m2", "Ll5/g;", "approachMeasureScope", "Lo4/m$c;", "X2", "()Lo4/m$c;", "tail", "c4", "()Ln5/f1;", "wrappedNonNull", "n2", "b", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 extends f1 {

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private static final o3 f51159o2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name and from kotlin metadata */
    private e0 layoutModifierNode;

    /* JADX INFO: renamed from: k2, reason: collision with root package name and from kotlin metadata */
    private l6.c lookaheadConstraints;

    /* JADX INFO: renamed from: l2, reason: collision with root package name and from kotlin metadata */
    private t0 lookaheadDelegate;

    /* JADX INFO: renamed from: m2, reason: collision with root package name and from kotlin metadata */
    private C2394g approachMeasureScope;

    /* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Ln5/f0$b;", "Ln5/t0;", "<init>", "(Ln5/f0;)V", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "Ll5/a;", "alignmentLine", "", "k1", "(Ll5/a;)I", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", "m0", OTUXParamsKeys.OT_UX_WIDTH, "W", "s", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b extends t0 {
        public b() {
            super(f0.this);
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int W(int width) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.c4().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            return layoutModifierNode.G(this, lookaheadDelegate, width);
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int j0(int height) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.c4().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            return layoutModifierNode.v(this, lookaheadDelegate, height);
        }

        @Override // n5.s0
        public int k1(AbstractC2370a alignmentLine) {
            int iB = g0.b(this, alignmentLine);
            m2().u(alignmentLine, iB);
            return iB;
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int m0(int height) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.c4().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            return layoutModifierNode.M(this, lookaheadDelegate, height);
        }

        @Override // kotlin.InterfaceC2451u0
        public AbstractC2444s1 n0(long constraints) {
            f0 f0Var = f0.this;
            e1(constraints);
            f0Var.f4(l6.c.a(constraints));
            e0 layoutModifierNode = f0Var.getLayoutModifierNode();
            t0 lookaheadDelegate = f0Var.c4().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            z2(layoutModifierNode.d(this, lookaheadDelegate, constraints));
            return this;
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int s(int width) {
            e0 layoutModifierNode = f0.this.getLayoutModifierNode();
            t0 lookaheadDelegate = f0.this.c4().getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            return layoutModifierNode.C(this, lookaheadDelegate, width);
        }
    }

    /* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0006\u0010\tR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"n5/f0$c", "Ll5/w0;", "Ll30/j0;", "m", "()V", "", "b", "I", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Ll5/a;", "l", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Ll5/c2;", "n", "()Lz30/l;", "rulers", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC2458w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ InterfaceC2458w0 f51164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int height;

        c(InterfaceC2458w0 interfaceC2458w0, f0 f0Var) {
            this.f51164a = interfaceC2458w0;
            t0 lookaheadDelegate = f0Var.getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            this.width = lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            t0 lookaheadDelegate2 = f0Var.getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate2);
            this.height = lookaheadDelegate2.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: b, reason: from getter */
        public int getHeight() {
            return this.height;
        }

        @Override // kotlin.InterfaceC2458w0
        /* JADX INFO: renamed from: c, reason: from getter */
        public int getWidth() {
            return this.width;
        }

        @Override // kotlin.InterfaceC2458w0
        public Map<AbstractC2370a, Integer> l() {
            return this.f51164a.l();
        }

        @Override // kotlin.InterfaceC2458w0
        public void m() {
            this.f51164a.m();
        }

        @Override // kotlin.InterfaceC2458w0
        public z30.l<InterfaceC2381c2, l30.j0> n() {
            return this.f51164a.n();
        }
    }

    static {
        o3 o3VarA = v4.r0.a();
        o3VarA.l(v4.r1.INSTANCE.b());
        o3VarA.w(1.0f);
        o3VarA.v(p3.INSTANCE.b());
        f51159o2 = o3VarA;
    }

    public f0(j0 j0Var, e0 e0Var) {
        super(j0Var);
        this.layoutModifierNode = e0Var;
        C2394g c2394g = null;
        this.lookaheadDelegate = j0Var.getLookaheadRoot() != null ? new b() : null;
        if ((e0Var.getNode().getKindSet() & h1.a(512)) != 0) {
            kotlin.jvm.internal.s.g(e0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            c2394g = new C2394g(this, (InterfaceC2386e) e0Var);
        }
        this.approachMeasureScope = c2394g;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void d4() {
        /*
            r8 = this;
            boolean r0 = r8.getIsShallowPlacing()
            if (r0 == 0) goto L7
            return
        L7:
            r8.t3()
            n5.f1 r0 = r8.c4()
            l5.g r1 = r8.approachMeasureScope
            r2 = 0
            if (r1 == 0) goto L6b
            l5.e r3 = r1.getApproachNode()
            l5.s1$a r4 = r8.getPlacementScope()
            n5.t0 r5 = r8.getLookaheadDelegate()
            kotlin.jvm.internal.s.f(r5)
            l5.p0 r5 = r5.getLookaheadLayoutCoordinates()
            boolean r3 = r3.r1(r4, r5)
            if (r3 != 0) goto L67
            boolean r1 = r1.getApproachMeasureRequired()
            if (r1 != 0) goto L67
            long r3 = r8.b()
            n5.t0 r1 = r8.getLookaheadDelegate()
            r5 = 0
            if (r1 == 0) goto L46
            long r6 = r1.s2()
            l6.s r1 = l6.s.b(r6)
            goto L47
        L46:
            r1 = r5
        L47:
            boolean r1 = l6.s.d(r3, r1)
            if (r1 == 0) goto L67
            long r3 = r0.b()
            n5.t0 r1 = r0.getLookaheadDelegate()
            if (r1 == 0) goto L5f
            long r5 = r1.s2()
            l6.s r5 = l6.s.b(r5)
        L5f:
            boolean r1 = l6.s.d(r3, r5)
            if (r1 == 0) goto L67
            r1 = 1
            goto L68
        L67:
            r1 = r2
        L68:
            r0.E3(r1)
        L6b:
            boolean r1 = r8.getIsPlacingForAlignment()
            r0.W1(r1)
            l5.w0 r1 = r8.x1()
            r1.m()
            r0.W1(r2)
            r0.E3(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.f0.d4():void");
    }

    @Override // n5.f1
    public void G2() {
        if (getLookaheadDelegate() == null) {
            g4(new b());
        }
    }

    @Override // n5.f1
    /* JADX INFO: renamed from: T2, reason: from getter */
    public t0 getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // kotlin.InterfaceC2454v
    public int W(int width) {
        C2394g c2394g = this.approachMeasureScope;
        return c2394g != null ? c2394g.getApproachNode().R1(c2394g, c4(), width) : this.layoutModifierNode.G(this, c4(), width);
    }

    @Override // n5.f1
    public m.c X2() {
        return this.layoutModifierNode.getNode();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n5.f1, kotlin.AbstractC2444s1
    public void a1(long position, float zIndex, y4.c layer) {
        super.a1(position, zIndex, layer);
        d4();
    }

    /* JADX INFO: renamed from: a4, reason: from getter */
    public final e0 getLayoutModifierNode() {
        return this.layoutModifierNode;
    }

    /* JADX INFO: renamed from: b4, reason: from getter */
    public final l6.c getLookaheadConstraints() {
        return this.lookaheadConstraints;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n5.f1, kotlin.AbstractC2444s1
    public void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) {
        super.c1(position, zIndex, layerBlock);
        d4();
    }

    public final f1 c4() {
        f1 wrapped = getWrapped();
        kotlin.jvm.internal.s.f(wrapped);
        return wrapped;
    }

    public final void e4(e0 e0Var) {
        if (!kotlin.jvm.internal.s.e(e0Var, this.layoutModifierNode)) {
            m.c node = e0Var.getNode();
            if ((node.getKindSet() & h1.a(512)) != 0) {
                kotlin.jvm.internal.s.g(e0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                InterfaceC2386e interfaceC2386e = (InterfaceC2386e) e0Var;
                C2394g c2394g = this.approachMeasureScope;
                if (c2394g != null) {
                    c2394g.P(interfaceC2386e);
                } else {
                    c2394g = new C2394g(this, interfaceC2386e);
                }
                this.approachMeasureScope = c2394g;
            } else {
                this.approachMeasureScope = null;
            }
        }
        this.layoutModifierNode = e0Var;
    }

    public final void f4(l6.c cVar) {
        this.lookaheadConstraints = cVar;
    }

    protected void g4(t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    @Override // kotlin.InterfaceC2454v
    public int j0(int height) {
        C2394g c2394g = this.approachMeasureScope;
        return c2394g != null ? c2394g.getApproachNode().c1(c2394g, c4(), height) : this.layoutModifierNode.v(this, c4(), height);
    }

    @Override // n5.s0
    public int k1(AbstractC2370a alignmentLine) {
        t0 lookaheadDelegate = getLookaheadDelegate();
        return lookaheadDelegate != null ? lookaheadDelegate.k2(alignmentLine) : g0.b(this, alignmentLine);
    }

    @Override // kotlin.InterfaceC2454v
    public int m0(int height) {
        C2394g c2394g = this.approachMeasureScope;
        return c2394g != null ? c2394g.getApproachNode().n2(c2394g, c4(), height) : this.layoutModifierNode.M(this, c4(), height);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    @Override // kotlin.InterfaceC2451u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.AbstractC2444s1 n0(long r7) {
        /*
            r6 = this;
            boolean r0 = r6.getForceMeasureWithLookaheadConstraints()
            if (r0 == 0) goto L17
            l6.c r7 = r6.lookaheadConstraints
            if (r7 == 0) goto Lf
            long r7 = r7.getValue()
            goto L17
        Lf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Lookahead constraints cannot be null in approach pass."
            r7.<init>(r8)
            throw r7
        L17:
            n5.f1.y2(r6, r7)
            l5.g r0 = Z3(r6)
            if (r0 == 0) goto Lb2
            l5.e r1 = r0.getApproachNode()
            long r2 = r0.H()
            boolean r2 = r1.e1(r2)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L3d
            l6.c r2 = r6.getLookaheadConstraints()
            boolean r2 = l6.c.e(r7, r2)
            if (r2 != 0) goto L3b
            goto L3d
        L3b:
            r2 = r4
            goto L3e
        L3d:
            r2 = r3
        L3e:
            r0.M(r2)
            boolean r2 = r0.getApproachMeasureRequired()
            if (r2 != 0) goto L4e
            n5.f1 r2 = r6.c4()
            r2.D3(r3)
        L4e:
            n5.f1 r2 = r6.c4()
            l5.w0 r7 = r1.j0(r0, r2, r7)
            n5.f1 r8 = r6.c4()
            r8.D3(r4)
            int r8 = r7.getWidth()
            n5.t0 r1 = r6.getLookaheadDelegate()
            kotlin.jvm.internal.s.f(r1)
            int r1 = r1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()
            if (r8 != r1) goto L80
            int r8 = r7.getHeight()
            n5.t0 r1 = r6.getLookaheadDelegate()
            kotlin.jvm.internal.s.f(r1)
            int r1 = r1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()
            if (r8 != r1) goto L80
            goto L81
        L80:
            r3 = r4
        L81:
            boolean r8 = r0.getApproachMeasureRequired()
            if (r8 != 0) goto Lbe
            n5.f1 r8 = r6.c4()
            long r0 = r8.b()
            n5.f1 r8 = r6.c4()
            n5.t0 r8 = r8.getLookaheadDelegate()
            if (r8 == 0) goto La2
            long r4 = r8.s2()
            l6.s r8 = l6.s.b(r4)
            goto La3
        La2:
            r8 = 0
        La3:
            boolean r8 = l6.s.d(r0, r8)
            if (r8 == 0) goto Lbe
            if (r3 != 0) goto Lbe
            n5.f0$c r8 = new n5.f0$c
            r8.<init>(r7, r6)
            r7 = r8
            goto Lbe
        Lb2:
            n5.e0 r0 = r6.getLayoutModifierNode()
            n5.f1 r1 = r6.c4()
            l5.w0 r7 = r0.d(r6, r1, r7)
        Lbe:
            r6.H3(r7)
            r6.s3()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.f0.n0(long):l5.s1");
    }

    @Override // kotlin.InterfaceC2454v
    public int s(int width) {
        C2394g c2394g = this.approachMeasureScope;
        return c2394g != null ? c2394g.getApproachNode().j1(c2394g, c4(), width) : this.layoutModifierNode.C(this, c4(), width);
    }

    @Override // n5.f1
    public void x3(v4.l1 canvas, y4.c graphicsLayer) {
        f1 wrapped;
        c4().D2(canvas, graphicsLayer);
        if (!n0.b(getLayoutNode()).getShowLayoutBounds() || (wrapped = getWrapped()) == null) {
            return;
        }
        if (l6.s.e(b(), wrapped.b()) && l6.o.h(wrapped.getPosition(), l6.o.INSTANCE.b())) {
            return;
        }
        E2(canvas, f51159o2);
    }
}
