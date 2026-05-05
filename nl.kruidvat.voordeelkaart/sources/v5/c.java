package v5;

import android.os.Trace;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f2.q;
import f2.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l6.o;
import l6.s;
import n5.f1;
import n5.h1;
import n5.j;
import n5.j0;
import n5.k;
import n5.p1;
import n5.w0;
import u4.MutableRect;
import v4.k3;
import v4.l3;
import z30.l;

/* JADX INFO: compiled from: RectManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\tJ\u001b\u0010\u0010\u001a\u00020\u0007*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010!\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0019J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0007¢\u0006\u0004\b'\u0010\u0019JA\u00102\u001a\u0002012\u0006\u0010(\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\u0006\u0010-\u001a\u00020,2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00070.¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b4\u0010\tJ%\u00107\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b9\u0010\tJ\u001f\u0010;\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010:\u001a\u00020\u0012¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b=\u0010\u0017J\u0015\u0010>\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b>\u0010\tJ\u0015\u0010?\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b?\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010F\u001a\u00020B8\u0006¢\u0006\f\n\u0004\b\u0010\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010HR \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070K0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010LR\u0016\u0010O\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010NR\u0016\u0010P\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010NR\u0016\u0010Q\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010NR\u0018\u0010S\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010RR\u0016\u0010U\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010TR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010VR\u0014\u0010Y\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010X¨\u0006Z"}, d2 = {"Lv5/c;", "", "Lf2/q;", "Ln5/j0;", "layoutNodes", "<init>", "(Lf2/q;)V", "Ll30/j0;", "r", "(Ln5/j0;)V", "layoutNode", "h", "g", "Ln5/f1;", "Lu4/c;", "rect", "b", "(Ln5/f1;Lu4/c;)V", "", "f", "(Ln5/f1;)Z", "Ll6/o;", "n", "(Ln5/j0;)J", "i", "()V", "screenOffset", "windowOffset", "Lv4/k3;", "viewToWindowMatrix", "", "windowWidth", "windowHeight", "v", "(JJ[FII)V", "c", "ensureSomethingScheduled", "s", "(Z)V", "q", "id", "", "throttleMillis", "debounceMillis", "Ln5/j;", "node", "Lkotlin/Function1;", "Lv5/e;", "callback", "Ln5/j$a;", "o", "(IJJLn5/j;Lz30/l;)Ln5/j$a;", "j", "focusable", "gesturable", "u", "(Ln5/j0;ZZ)V", "k", "forceUpdate", "l", "(Ln5/j0;Z)V", "d", "p", "t", "a", "Lf2/q;", "Lv5/a;", "Lv5/a;", "e", "()Lv5/a;", "rects", "Lv5/f;", "Lv5/f;", "throttledCallbacks", "Lf2/q0;", "Lkotlin/Function0;", "Lf2/q0;", "callbacks", "Z", "isDirty", "isScreenOrWindowDirty", "isFragmented", "Ljava/lang/Object;", "dispatchToken", "J", "scheduledDispatchDeadline", "Lz30/a;", "dispatchLambda", "Lu4/c;", "cachedRect", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final q<j0> layoutNodes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isScreenOrWindowDirty;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isFragmented;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Object dispatchToken;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v5.a rects = new v5.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f throttledCallbacks = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final q0<z30.a<l30.j0>> callbacks = new q0<>(0, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long scheduledDispatchDeadline = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final z30.a<l30.j0> dispatchLambda = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableRect cachedRect = new MutableRect(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: compiled from: RectManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.a<l30.j0> {
        a() {
            super(0);
        }

        public final void a() {
            c.this.dispatchToken = null;
            c cVar = c.this;
            Trace.beginSection("OnPositionedDispatch");
            try {
                cVar.c();
                l30.j0 j0Var = l30.j0.f45804a;
            } finally {
                Trace.endSection();
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    public c(q<j0> qVar) {
        this.layoutNodes = qVar;
    }

    private final void b(f1 f1Var, MutableRect mutableRect) {
        while (f1Var != null) {
            j0 layoutNode = f1Var.getLayoutNode();
            if (f1Var == layoutNode.y0() && !layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot()) {
                long jD = d(layoutNode);
                if (!o.h(jD, o.INSTANCE.a())) {
                    float fI = o.i(jD);
                    mutableRect.m(u4.e.e((((long) Float.floatToRawIntBits(o.j(jD))) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32)));
                    return;
                }
            }
            p1 layer = f1Var.getLayer();
            if (layer != null) {
                float[] fArrMo2getUnderlyingMatrixsQKQjiQ = layer.mo2getUnderlyingMatrixsQKQjiQ();
                if (!l3.a(fArrMo2getUnderlyingMatrixsQKQjiQ)) {
                    k3.h(fArrMo2getUnderlyingMatrixsQKQjiQ, mutableRect);
                }
            }
            long position = f1Var.getPosition();
            float fI2 = o.i(position);
            mutableRect.m(u4.e.e((((long) Float.floatToRawIntBits(o.j(position))) & 4294967295L) | (Float.floatToRawIntBits(fI2) << 32)));
            f1Var = f1Var.getWrappedBy();
        }
    }

    private final boolean f(f1 f1Var) {
        p1 layer = f1Var.getLayer();
        return (layer == null || l3.a(layer.mo2getUnderlyingMatrixsQKQjiQ())) ? false : true;
    }

    private final void g(j0 layoutNode) {
        layoutNode.S1(true);
        layoutNode.W1(o.INSTANCE.a());
        f1 f1VarY0 = layoutNode.y0();
        w0 w0VarP0 = layoutNode.p0();
        int iM0 = w0VarP0.M0();
        int iF0 = w0VarP0.F0();
        MutableRect mutableRect = this.cachedRect;
        mutableRect.g(0.0f, 0.0f, iM0, iF0);
        b(f1VarY0, mutableRect);
        int left = (int) mutableRect.getLeft();
        int top = (int) mutableRect.getTop();
        int right = (int) mutableRect.getRight();
        int bottom = (int) mutableRect.getBottom();
        int semanticsId = layoutNode.getSemanticsId();
        boolean addedToRectList = layoutNode.getAddedToRectList();
        layoutNode.P1(true);
        if (!addedToRectList || !this.rects.m(semanticsId, left, top, right, bottom)) {
            j0 j0VarC0 = layoutNode.C0();
            v5.a.f(this.rects, semanticsId, left, top, right, bottom, j0VarC0 != null ? j0VarC0.getSemanticsId() : -1, layoutNode.getNodes().p(h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT)), layoutNode.getNodes().p(h1.a(16)), this.throttledCallbacks.j().a(semanticsId), 0, 512, null);
        }
        i();
    }

    private final void h(j0 layoutNode) {
        g(layoutNode);
        b4.c<j0> cVarK0 = layoutNode.K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.F()) {
                h(j0Var);
            }
        }
    }

    public static /* synthetic */ void m(c cVar, j0 j0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        cVar.l(j0Var, z11);
    }

    private final long n(j0 j0Var) {
        f1 f1VarY0 = j0Var.y0();
        long jB = o.INSTANCE.b();
        for (f1 f1VarA0 = j0Var.a0(); f1VarA0 != null && f1VarA0 != f1VarY0; f1VarA0 = f1VarA0.getWrappedBy()) {
            if (f(f1VarA0)) {
                return o.INSTANCE.a();
            }
            jB = o.m(jB, f1VarA0.getPosition());
        }
        return jB;
    }

    private final void r(j0 j0Var) {
        if (!j0Var.getHasPositionalLayerTransformationsInOffsetFromRoot() || f(j0Var.y0())) {
            return;
        }
        j0Var.S1(false);
        if (j0Var.getOuterToInnerOffsetDirty()) {
            j0Var.c2(n(j0Var));
            j0Var.d2(false);
        }
        if (o.h(j0Var.getOuterToInnerOffset(), o.INSTANCE.a())) {
            return;
        }
        b4.c<j0> cVarK0 = j0Var.K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            r(j0VarArr[i11]);
        }
    }

    public final void c() {
        q();
        long jB = o4.c.b();
        boolean z11 = this.isDirty;
        boolean z12 = z11 || this.isScreenOrWindowDirty;
        if (z11) {
            this.isDirty = false;
            q0<z30.a<l30.j0>> q0Var = this.callbacks;
            Object[] objArr = q0Var.content;
            int i11 = q0Var._size;
            for (int i12 = 0; i12 < i11; i12++) {
                ((z30.a) objArr[i12]).invoke();
            }
            v5.a aVar = this.rects;
            long[] jArr = aVar.items;
            int i13 = aVar.itemsSize;
            for (int i14 = 0; i14 < jArr.length - 2 && i14 < i13; i14 += 3) {
                long j11 = jArr[i14 + 2];
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    this.throttledCallbacks.g(33554431 & ((int) j11), jArr[i14], jArr[i14 + 1], jB);
                }
            }
            this.rects.a();
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            this.throttledCallbacks.f(jB);
        }
        if (z12) {
            this.throttledCallbacks.e(jB);
        }
        if (this.isFragmented) {
            this.isFragmented = false;
            this.rects.b();
        }
        this.throttledCallbacks.p(jB);
        if (this.throttledCallbacks.getMinDebounceDeadline() > 0) {
            s(true);
        }
    }

    public final long d(j0 layoutNode) {
        long jD = this.rects.d(layoutNode.getSemanticsId());
        if (jD == Long.MAX_VALUE) {
            return o.INSTANCE.a();
        }
        return o.d((((long) ((int) (jD >> 32))) << 32) | (((long) ((int) jD)) & 4294967295L));
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final v5.a getRects() {
        return this.rects;
    }

    public final void i() {
        this.isDirty = true;
    }

    public final void j(j0 layoutNode) {
        if (layoutNode.getAddedToRectList()) {
            this.isDirty = true;
            this.rects.h(layoutNode.getSemanticsId());
        }
        s(true);
    }

    public final void k(j0 layoutNode) {
        if (layoutNode.F()) {
            long jN = n(layoutNode);
            if (!d.d(jN)) {
                h(layoutNode);
                return;
            }
            layoutNode.c2(jN);
            layoutNode.d2(false);
            b4.c<j0> cVarK0 = layoutNode.K0();
            j0[] j0VarArr = cVarK0.content;
            int iL = cVarK0.getSize();
            for (int i11 = 0; i11 < iL; i11++) {
                m(this, j0VarArr[i11], false, 2, null);
            }
            j(layoutNode);
        }
    }

    public final void l(j0 layoutNode, boolean forceUpdate) {
        long jB;
        long j11;
        long j12;
        if (layoutNode.F()) {
            j0 j0VarC0 = layoutNode.C0();
            if (j0VarC0 == null || j0VarC0.getHasPositionalLayerTransformationsInOffsetFromRoot()) {
                jB = j0VarC0 == null ? o.INSTANCE.b() : o.INSTANCE.a();
            } else {
                if (j0VarC0.getOuterToInnerOffsetDirty()) {
                    j0VarC0.d2(false);
                    j0VarC0.c2(n(j0VarC0));
                }
                jB = j0VarC0.getOuterToInnerOffset();
            }
            f1 f1VarY0 = layoutNode.y0();
            if (!d.d(jB) || f(f1VarY0)) {
                h(layoutNode);
                return;
            }
            if (layoutNode.getHasPositionalLayerTransformationsInOffsetFromRoot()) {
                h(layoutNode);
                r(layoutNode);
                return;
            }
            long jM = o.m(jB, f1VarY0.getPosition());
            w0 w0VarP0 = layoutNode.p0();
            int iM0 = w0VarP0.M0();
            int iF0 = w0VarP0.F0();
            long jC = s.c((((long) iM0) << 32) | (((long) iF0) & 4294967295L));
            int semanticsId = layoutNode.getSemanticsId();
            if (layoutNode.getAddedToRectList()) {
                if (forceUpdate || !o.h(jM, layoutNode.getLastOffsetFromParent()) || !s.e(jC, layoutNode.getLastSize())) {
                    if (j0VarC0 != null) {
                        this.rects.j(semanticsId, j0VarC0.getSemanticsId(), o.i(jM), o.j(jM), iM0, iF0);
                    } else {
                        this.rects.i(semanticsId, o.i(jM), o.j(jM), o.i(jM) + iM0, o.j(jM) + iF0);
                    }
                    i();
                }
                j11 = jM;
                j12 = jC;
            } else {
                layoutNode.P1(true);
                boolean zP = layoutNode.getNodes().p(h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
                boolean zP2 = layoutNode.getNodes().p(h1.a(16));
                boolean zA = this.throttledCallbacks.j().a(semanticsId);
                if (j0VarC0 != null) {
                    j11 = jM;
                    j12 = jC;
                    this.rects.g(semanticsId, j0VarC0.getSemanticsId(), o.i(jM), o.j(jM), iM0, iF0, zP, zP2, zA);
                } else {
                    j11 = jM;
                    j12 = jC;
                    v5.a.f(this.rects, semanticsId, o.i(j11), o.j(j11), o.i(j11) + iM0, o.j(j11) + iF0, 0, zP, zP2, zA, 0, 544, null);
                }
                i();
            }
            layoutNode.X1(j12);
            layoutNode.W1(j11);
        }
    }

    public final j.a o(int id2, long throttleMillis, long debounceMillis, j node, l<? super e, l30.j0> callback) {
        j.a aVarN = this.throttledCallbacks.n(id2, throttleMillis, debounceMillis, node, callback);
        if (k.q(node.getNode()).getAddedToRectList()) {
            this.rects.o(id2, true);
        }
        i();
        s(true);
        return aVarN;
    }

    public final void p(j0 layoutNode) {
        if (layoutNode.getAddedToRectList()) {
            this.rects.k(layoutNode.getSemanticsId());
            layoutNode.P1(false);
            i();
            this.isFragmented = true;
        }
    }

    public final void q() {
        Object obj = this.dispatchToken;
        if (obj != null) {
            o4.c.e(obj);
            this.dispatchToken = null;
        }
    }

    public final void s(boolean ensureSomethingScheduled) {
        boolean z11 = (ensureSomethingScheduled && this.dispatchToken == null) ? false : true;
        long jI = this.throttledCallbacks.getMinDebounceDeadline();
        if (jI >= 0 || !z11) {
            if (this.scheduledDispatchDeadline == jI && z11) {
                return;
            }
            Object obj = this.dispatchToken;
            if (obj != null) {
                o4.c.e(obj);
            }
            long jB = o4.c.b();
            long jMax = Math.max(jI, ((long) 16) + jB);
            this.scheduledDispatchDeadline = jMax;
            this.dispatchToken = o4.c.c(jMax - jB, this.dispatchLambda);
        }
    }

    public final void t(j0 layoutNode) {
        this.rects.o(layoutNode.getSemanticsId(), false);
    }

    public final void u(j0 layoutNode, boolean focusable, boolean gesturable) {
        if (layoutNode.d()) {
            this.rects.n(layoutNode.getSemanticsId(), focusable, gesturable);
        }
    }

    public final void v(long screenOffset, long windowOffset, float[] viewToWindowMatrix, int windowWidth, int windowHeight) {
        int iC = d.c(viewToWindowMatrix);
        f fVar = this.throttledCallbacks;
        if ((iC & 2) != 0) {
            viewToWindowMatrix = null;
        }
        this.isScreenOrWindowDirty = fVar.q(screenOffset, windowOffset, viewToWindowMatrix, windowWidth, windowHeight) || this.isScreenOrWindowDirty;
    }
}
