package n5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.Metadata;
import n5.j0;
import v4.d3;
import v4.o3;
import v4.p3;

/* JADX INFO: compiled from: InnerNodeCoordinator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 H2\u00020\u0001:\u0002IJB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J'\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010\"\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001fH\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010+\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b+\u0010,J7\u00107\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108R\u001a\u0010>\u001a\u0002098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R.\u0010G\u001a\u0004\u0018\u00010?2\b\u0010@\u001a\u0004\u0018\u00010?8\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006K"}, d2 = {"Ln5/y;", "Ln5/f1;", "Ln5/j0;", "layoutNode", "<init>", "(Ln5/j0;)V", "Ll30/j0;", "a4", "()V", "G2", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "W", "m0", "s", "Ll6/o;", "position", "", "zIndex", "Ly4/c;", "layer", "a1", "(JFLy4/c;)V", "Lkotlin/Function1;", "Lv4/d3;", "layerBlock", "c1", "(JFLz30/l;)V", "Ll5/a;", "alignmentLine", "k1", "(Ll5/a;)I", "Lv4/l1;", "canvas", "graphicsLayer", "x3", "(Lv4/l1;Ly4/c;)V", "Ln5/f1$f;", "hitTestSource", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "", "isInLayer", "i3", "(Ln5/f1$f;JLn5/w;IZ)V", "Ln5/e2;", "j2", "Ln5/e2;", "Z3", "()Ln5/e2;", "tail", "Ln5/t0;", "value", "k2", "Ln5/t0;", "T2", "()Ln5/t0;", "b4", "(Ln5/t0;)V", "lookaheadDelegate", "l2", "b", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y extends f1 {

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private static final o3 f51455m2;

    /* JADX INFO: renamed from: j2, reason: collision with root package name and from kotlin metadata */
    private final e2 tail;

    /* JADX INFO: renamed from: k2, reason: collision with root package name and from kotlin metadata */
    private t0 lookaheadDelegate;

    /* JADX INFO: compiled from: InnerNodeCoordinator.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Ln5/y$b;", "Ln5/t0;", "<init>", "(Ln5/y;)V", "Ll6/c;", "constraints", "Ll5/s1;", "n0", "(J)Ll5/s1;", "Ll5/a;", "alignmentLine", "", "k1", "(Ll5/a;)I", "Ll30/j0;", "u2", "()V", OTUXParamsKeys.OT_UX_HEIGHT, "j0", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "W", "m0", "s", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b extends t0 {
        public b() {
            super(y.this);
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int W(int width) {
            return getLayoutNode().o1(width);
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int j0(int height) {
            return getLayoutNode().p1(height);
        }

        @Override // n5.s0
        public int k1(AbstractC2370a alignmentLine) {
            Integer num = j2().u().get(alignmentLine);
            int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
            m2().u(alignmentLine, iIntValue);
            return iIntValue;
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int m0(int height) {
            return getLayoutNode().k1(height);
        }

        @Override // kotlin.InterfaceC2451u0
        public AbstractC2444s1 n0(long constraints) {
            e1(constraints);
            b4.c<j0> cVarK0 = getLayoutNode().K0();
            j0[] j0VarArr = cVarK0.content;
            int size = cVarK0.getSize();
            for (int i11 = 0; i11 < size; i11++) {
                u0 u0VarM0 = j0VarArr[i11].m0();
                kotlin.jvm.internal.s.f(u0VarM0);
                u0VarM0.A2(j0.g.NotUsed);
            }
            z2(getLayoutNode().getMeasurePolicy().f(this, getLayoutNode().P(), constraints));
            return this;
        }

        @Override // n5.t0, kotlin.InterfaceC2454v
        public int s(int width) {
            return getLayoutNode().j1(width);
        }

        @Override // n5.t0
        protected void u2() {
            u0 u0VarM0 = getLayoutNode().m0();
            kotlin.jvm.internal.s.f(u0VarM0);
            u0VarM0.n2();
        }
    }

    static {
        o3 o3VarA = v4.r0.a();
        o3VarA.l(v4.r1.INSTANCE.f());
        o3VarA.w(1.0f);
        o3VarA.v(p3.INSTANCE.b());
        f51455m2 = o3VarA;
    }

    public y(j0 j0Var) {
        super(j0Var);
        this.tail = new e2();
        X2().Y2(this);
        this.lookaheadDelegate = j0Var.getLookaheadRoot() != null ? new b() : null;
    }

    private final void a4() {
        if (getIsShallowPlacing()) {
            return;
        }
        getLayoutNode().p0().p2();
    }

    @Override // n5.f1
    public void G2() {
        if (getLookaheadDelegate() == null) {
            b4(new b());
        }
    }

    @Override // n5.f1
    /* JADX INFO: renamed from: T2, reason: from getter */
    public t0 getLookaheadDelegate() {
        return this.lookaheadDelegate;
    }

    @Override // kotlin.InterfaceC2454v
    public int W(int width) {
        return getLayoutNode().l1(width);
    }

    @Override // n5.f1
    /* JADX INFO: renamed from: Z3, reason: from getter and merged with bridge method [inline-methods] */
    public e2 X2() {
        return this.tail;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n5.f1, kotlin.AbstractC2444s1
    public void a1(long position, float zIndex, y4.c layer) {
        super.a1(position, zIndex, layer);
        a4();
    }

    protected void b4(t0 t0Var) {
        this.lookaheadDelegate = t0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n5.f1, kotlin.AbstractC2444s1
    public void c1(long position, float zIndex, z30.l<? super d3, l30.j0> layerBlock) {
        super.c1(position, zIndex, layerBlock);
        a4();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // n5.f1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i3(n5.f1.f r11, long r12, n5.w r14, int r15, boolean r16) {
        /*
            r10 = this;
            n5.j0 r0 = r10.getLayoutNode()
            boolean r0 = r11.b(r0)
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L39
            boolean r0 = r10.Y3(r12)
            if (r0 == 0) goto L17
            r6 = r15
            r5 = r16
        L15:
            r0 = r4
            goto L3d
        L17:
            h5.m0$a r0 = h5.m0.INSTANCE
            int r0 = r0.d()
            r6 = r15
            boolean r0 = h5.m0.i(r15, r0)
            if (r0 == 0) goto L3a
            long r7 = r10.U2()
            float r0 = r10.C2(r12, r7)
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r7 = 2147483647(0x7fffffff, float:NaN)
            r0 = r0 & r7
            r7 = 2139095040(0x7f800000, float:Infinity)
            if (r0 >= r7) goto L3a
            goto L15
        L39:
            r6 = r15
        L3a:
            r0 = r5
            r5 = r16
        L3d:
            if (r0 == 0) goto L87
            int r7 = n5.w.d(r14)
            n5.j0 r0 = r10.getLayoutNode()
            b4.c r0 = r0.J0()
            T[] r8 = r0.content
            int r0 = r0.getSize()
            int r0 = r0 - r4
            r9 = r0
        L53:
            if (r9 < 0) goto L84
            r0 = r8[r9]
            n5.j0 r0 = (n5.j0) r0
            boolean r4 = r0.F()
            if (r4 == 0) goto L7e
            r1 = r6
            r6 = r5
            r5 = r1
            r2 = r12
            r4 = r14
            r1 = r0
            r0 = r11
            r0.c(r1, r2, r4, r5, r6)
            boolean r0 = r14.o()
            if (r0 != 0) goto L70
            goto L7f
        L70:
            n5.f1 r0 = r1.y0()
            boolean r0 = r0.M3()
            if (r0 == 0) goto L84
            r14.b()
            goto L7f
        L7e:
            r6 = r5
        L7f:
            int r9 = r9 + (-1)
            r5 = r6
            r6 = r15
            goto L53
        L84:
            n5.w.h(r14, r7)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.y.i3(n5.f1$f, long, n5.w, int, boolean):void");
    }

    @Override // kotlin.InterfaceC2454v
    public int j0(int height) {
        return getLayoutNode().n1(height);
    }

    @Override // n5.s0
    public int k1(AbstractC2370a alignmentLine) {
        t0 lookaheadDelegate = getLookaheadDelegate();
        if (lookaheadDelegate != null) {
            return lookaheadDelegate.k1(alignmentLine);
        }
        Integer num = L2().u().get(alignmentLine);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // kotlin.InterfaceC2454v
    public int m0(int height) {
        return getLayoutNode().i1(height);
    }

    @Override // kotlin.InterfaceC2451u0
    public AbstractC2444s1 n0(long constraints) {
        if (getForceMeasureWithLookaheadConstraints()) {
            t0 lookaheadDelegate = getLookaheadDelegate();
            kotlin.jvm.internal.s.f(lookaheadDelegate);
            constraints = lookaheadDelegate.n2();
        }
        e1(constraints);
        b4.c<j0> cVarK0 = getLayoutNode().K0();
        j0[] j0VarArr = cVarK0.content;
        int size = cVarK0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0VarArr[i11].p0().z2(j0.g.NotUsed);
        }
        H3(getLayoutNode().getMeasurePolicy().f(this, getLayoutNode().Q(), constraints));
        s3();
        return this;
    }

    @Override // kotlin.InterfaceC2454v
    public int s(int width) {
        return getLayoutNode().h1(width);
    }

    @Override // n5.f1
    public void x3(v4.l1 canvas, y4.c graphicsLayer) throws Throwable {
        q1 q1VarB = n0.b(getLayoutNode());
        b4.c<j0> cVarJ0 = getLayoutNode().J0();
        j0[] j0VarArr = cVarJ0.content;
        int size = cVarJ0.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.F()) {
                j0Var.J(canvas, graphicsLayer);
            }
        }
        if (q1VarB.getShowLayoutBounds()) {
            E2(canvas, f51455m2);
        }
    }
}
