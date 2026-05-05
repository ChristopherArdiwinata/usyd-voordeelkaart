package androidx.compose.ui.platform;

import android.os.Build;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import u4.MutableRect;
import v4.m3;
import v4.m4;
import v4.x2;
import v4.z3;

/* JADX INFO: compiled from: GraphicsLayerOwnerLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u000b0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010$J!\u0010*\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0016¢\u0006\u0004\b,\u0010\u0012J\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010\u0012J\u000f\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010\u0012J\u001f\u00101\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0006\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b5\u00106J9\u00107\u001a\u00020\u000b2\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0014H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u0014H\u0016¢\u0006\u0004\b<\u0010;R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010@R,\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010AR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010BR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010CR\u0016\u0010E\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010DR\u0014\u0010G\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010FR$\u0010L\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b<\u0010D\"\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010NR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010QR\u0014\u0010\u001a\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010WR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010CR\u0018\u0010]\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010\\R\u0016\u0010_\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010DR\u0016\u0010a\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010DR\u0016\u0010c\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010DR\"\u0010i\u001a\u00020d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bT\u0010g\"\u0004\b^\u0010hR\"\u0010k\u001a\u00020\u001f8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010D\u001a\u0004\bk\u0010l\"\u0004\b`\u0010KR\u0016\u0010n\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010DR \u0010s\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u000b0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0016¨\u0006v"}, d2 = {"Landroidx/compose/ui/platform/s1;", "Ln5/p1;", "", "Ly4/c;", "graphicsLayer", "Lv4/a3;", "context", "Landroidx/compose/ui/platform/r;", "ownerView", "Lkotlin/Function2;", "Lv4/l1;", "Ll30/j0;", "drawBlock", "Lkotlin/Function0;", "invalidateParentLayer", "<init>", "(Ly4/c;Lv4/a3;Landroidx/compose/ui/platform/r;Lz30/p;Lz30/a;)V", "s", "()V", "u", "Lv4/k3;", "o", "()[F", "n", "t", "Lv4/z3;", "scope", "h", "(Lv4/z3;)V", "Lu4/e;", "position", "", "i", "(J)Z", "Ll6/o;", "k", "(J)V", "Ll6/s;", "size", "e", "canvas", "parentLayer", "f", "(Lv4/l1;Ly4/c;)V", "l", "invalidate", "destroy", "point", "inverse", "d", "(JZ)J", "Lu4/c;", "rect", "g", "(Lu4/c;Z)V", "c", "(Lz30/p;Lz30/a;)V", "matrix", "b", "([F)V", "j", "a", "Ly4/c;", "Lv4/a3;", "Landroidx/compose/ui/platform/r;", "Lz30/p;", "Lz30/a;", "J", "Z", "isDestroyed", "[F", "matrixCache", "inverseMatrixCache", "value", "p", "(Z)V", "isDirty", "Ll6/e;", "Ll6/e;", "density", "Ll6/u;", "Ll6/u;", "layoutDirection", "Lx4/a;", "m", "Lx4/a;", "", "I", "mutatedFields", "Lv4/m4;", "transformOrigin", "Lv4/m3;", "Lv4/m3;", "outline", "q", "isMatrixDirty", "r", "isInverseMatrixDirty", "x", "isIdentity", "", "y", "F", "()F", "(F)V", "frameRate", "A", "isFrameRateFromParent", "()Z", "B", "drawnWithEnabledZ", "Lkotlin/Function1;", "Lx4/f;", "C", "Lz30/l;", "recordLambda", "getUnderlyingMatrix-sQKQjiQ", "underlyingMatrix", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s1 implements n5.p1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isFrameRateFromParent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean drawnWithEnabledZ;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private y4.c graphicsLayer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final v4.a3 context;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final r ownerView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private z30.p<? super v4.l1, ? super y4.c, l30.j0> drawBlock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private z30.a<l30.j0> invalidateParentLayer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private float[] inverseMatrixCache;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private v4.m3 outline;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isMatrixDirty;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isInverseMatrixDirty;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private float frameRate;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final float[] matrixCache = v4.k3.c(null, 1, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l6.e density = l6.g.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private l6.u layoutDirection = l6.u.Ltr;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final x4.a scope = new x4.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private long transformOrigin = m4.INSTANCE.a();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean isIdentity = true;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final z30.l<x4.f, l30.j0> recordLambda = new a();

    /* JADX INFO: compiled from: GraphicsLayerOwnerLayer.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<x4.f, l30.j0> {
        a() {
            super(1);
        }

        public final void a(x4.f fVar) {
            s1 s1Var = s1.this;
            v4.l1 l1VarE = fVar.getDrawContext().e();
            z30.p pVar = s1Var.drawBlock;
            if (pVar != null) {
                pVar.invoke(l1VarE, fVar.getDrawContext().getGraphicsLayer());
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(x4.f fVar) {
            a(fVar);
            return l30.j0.f45804a;
        }
    }

    public s1(y4.c cVar, v4.a3 a3Var, r rVar, z30.p<? super v4.l1, ? super y4.c, l30.j0> pVar, z30.a<l30.j0> aVar) {
        this.graphicsLayer = cVar;
        this.context = a3Var;
        this.ownerView = rVar;
        this.drawBlock = pVar;
        this.invalidateParentLayer = aVar;
        long j11 = Integer.MAX_VALUE;
        this.size = l6.s.c((j11 & 4294967295L) | (j11 << 32));
    }

    private final float[] n() {
        float[] fArrC = this.inverseMatrixCache;
        if (fArrC == null) {
            fArrC = v4.k3.c(null, 1, null);
            this.inverseMatrixCache = fArrC;
        }
        if (!this.isInverseMatrixDirty) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.isInverseMatrixDirty = false;
        float[] fArrO = o();
        if (this.isIdentity) {
            return fArrO;
        }
        if (c2.a(fArrO, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] o() {
        t();
        return this.matrixCache;
    }

    private final void p(boolean z11) {
        if (z11 != this.isDirty) {
            this.isDirty = z11;
            this.ownerView.T0(this, z11);
        }
    }

    private final void s() {
        if (Build.VERSION.SDK_INT >= 26) {
            v3.f4965a.a(this.ownerView);
        } else {
            this.ownerView.invalidate();
        }
    }

    private final void t() {
        if (this.isMatrixDirty) {
            y4.c cVar = this.graphicsLayer;
            long jB = (cVar.getPivotOffset() & 9223372034707292159L) == 9205357640488583168L ? u4.l.b(l6.t.e(this.size)) : cVar.getPivotOffset();
            v4.k3.k(this.matrixCache, Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), cVar.y(), cVar.z(), 0.0f, cVar.q(), cVar.r(), cVar.s(), cVar.t(), cVar.u(), 0.0f, 1040, null);
            this.isMatrixDirty = false;
            this.isIdentity = v4.l3.a(this.matrixCache);
        }
    }

    private final void u() {
        z30.a<l30.j0> aVar;
        v4.m3 m3Var = this.outline;
        if (m3Var == null) {
            return;
        }
        y4.e.b(this.graphicsLayer, m3Var);
        if (!(m3Var instanceof m3.a) || Build.VERSION.SDK_INT >= 33 || (aVar = this.invalidateParentLayer) == null) {
            return;
        }
        aVar.invoke();
    }

    @Override // n5.p1
    public void b(float[] matrix) {
        v4.k3.o(matrix, o());
    }

    @Override // n5.p1
    public void c(z30.p<? super v4.l1, ? super y4.c, l30.j0> drawBlock, z30.a<l30.j0> invalidateParentLayer) {
        v4.a3 a3Var = this.context;
        if (a3Var == null) {
            k5.a.d("currently reuse is only supported when we manage the layer lifecycle");
            throw new KotlinNothingValueException();
        }
        if (!this.graphicsLayer.getIsReleased()) {
            k5.a.a("layer should have been released before reuse");
        }
        this.graphicsLayer = a3Var.a();
        this.isDestroyed = false;
        this.drawBlock = drawBlock;
        this.invalidateParentLayer = invalidateParentLayer;
        this.isMatrixDirty = false;
        this.isInverseMatrixDirty = false;
        this.isIdentity = true;
        v4.k3.i(this.matrixCache);
        float[] fArr = this.inverseMatrixCache;
        if (fArr != null) {
            v4.k3.i(fArr);
        }
        this.transformOrigin = m4.INSTANCE.a();
        this.drawnWithEnabledZ = false;
        long j11 = Integer.MAX_VALUE;
        this.size = l6.s.c((j11 & 4294967295L) | (j11 << 32));
        this.outline = null;
        this.mutatedFields = 0;
    }

    @Override // n5.p1
    public long d(long point, boolean inverse) {
        float[] fArrO;
        if (inverse) {
            fArrO = n();
            if (fArrO == null) {
                return u4.e.INSTANCE.a();
            }
        } else {
            fArrO = o();
        }
        return this.isIdentity ? point : v4.k3.g(fArrO, point);
    }

    @Override // n5.p1
    public void destroy() {
        q(0.0f);
        r(false);
        this.drawBlock = null;
        this.invalidateParentLayer = null;
        this.isDestroyed = true;
        p(false);
        v4.a3 a3Var = this.context;
        if (a3Var != null) {
            a3Var.b(this.graphicsLayer);
            this.ownerView.Z0(this);
        }
    }

    @Override // n5.p1
    public void e(long size) {
        if (l6.s.e(size, this.size)) {
            return;
        }
        if (this.ownerView.getIsArrEnabled()) {
            this.ownerView.x(o4.l.INSTANCE.a());
        }
        this.size = size;
        invalidate();
    }

    @Override // n5.p1
    public void f(v4.l1 canvas, y4.c parentLayer) {
        l();
        this.drawnWithEnabledZ = this.graphicsLayer.v() > 0.0f;
        x4.d drawContext = this.scope.getDrawContext();
        drawContext.i(canvas);
        drawContext.f(parentLayer);
        y4.e.a(this.scope, this.graphicsLayer);
    }

    @Override // n5.p1
    public void g(MutableRect rect, boolean inverse) {
        float[] fArrN = inverse ? n() : o();
        if (this.isIdentity) {
            return;
        }
        if (fArrN == null) {
            rect.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            v4.k3.h(fArrN, rect);
        }
    }

    @Override // n5.p1
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo2getUnderlyingMatrixsQKQjiQ() {
        return o();
    }

    @Override // n5.p1
    public void h(z3 scope) {
        int iB;
        z30.a<l30.j0> aVar;
        int mutatedFields = scope.getMutatedFields() | this.mutatedFields;
        this.layoutDirection = scope.getLayoutDirection();
        this.density = scope.getGraphicsDensity();
        int i11 = mutatedFields & 4096;
        if (i11 != 0) {
            this.transformOrigin = scope.getTransformOrigin();
        }
        if ((mutatedFields & 1) != 0) {
            this.graphicsLayer.a0(scope.getScaleX());
        }
        if ((mutatedFields & 2) != 0) {
            this.graphicsLayer.b0(scope.getScaleY());
        }
        if ((mutatedFields & 4) != 0) {
            this.graphicsLayer.K(scope.getAlpha());
        }
        if ((mutatedFields & 8) != 0) {
            this.graphicsLayer.g0(scope.getTranslationX());
        }
        if ((mutatedFields & 16) != 0) {
            this.graphicsLayer.h0(scope.getTranslationY());
        }
        if ((mutatedFields & 32) != 0) {
            this.graphicsLayer.c0(scope.getShadowElevation());
            if (scope.getShadowElevation() > 0.0f && !this.drawnWithEnabledZ && (aVar = this.invalidateParentLayer) != null) {
                aVar.invoke();
            }
        }
        if ((mutatedFields & 64) != 0) {
            this.graphicsLayer.L(scope.getAmbientShadowColor());
        }
        if ((mutatedFields & 128) != 0) {
            this.graphicsLayer.e0(scope.getSpotShadowColor());
        }
        if ((mutatedFields & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            this.graphicsLayer.Y(scope.getRotationZ());
        }
        if ((mutatedFields & 256) != 0) {
            this.graphicsLayer.W(scope.getRotationX());
        }
        if ((mutatedFields & 512) != 0) {
            this.graphicsLayer.X(scope.getRotationY());
        }
        if ((mutatedFields & 2048) != 0) {
            this.graphicsLayer.N(scope.getCameraDistance());
        }
        if (i11 != 0) {
            if (m4.e(this.transformOrigin, m4.INSTANCE.a())) {
                this.graphicsLayer.S(u4.e.INSTANCE.b());
            } else {
                this.graphicsLayer.S(u4.e.e((((long) Float.floatToRawIntBits(m4.g(this.transformOrigin) * ((int) (this.size & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(m4.f(this.transformOrigin) * ((int) (this.size >> 32)))) << 32)));
            }
        }
        if ((mutatedFields & 16384) != 0) {
            this.graphicsLayer.O(scope.getClip());
        }
        if ((131072 & mutatedFields) != 0) {
            y4.c cVar = this.graphicsLayer;
            scope.G();
            cVar.V(null);
        }
        if ((262144 & mutatedFields) != 0) {
            this.graphicsLayer.P(scope.getColorFilter());
        }
        if ((524288 & mutatedFields) != 0) {
            this.graphicsLayer.M(scope.getBlendMode());
        }
        if ((32768 & mutatedFields) != 0) {
            y4.c cVar2 = this.graphicsLayer;
            int compositingStrategy = scope.getCompositingStrategy();
            x2.Companion companion = v4.x2.INSTANCE;
            if (v4.x2.e(compositingStrategy, companion.a())) {
                iB = y4.b.INSTANCE.a();
            } else if (v4.x2.e(compositingStrategy, companion.c())) {
                iB = y4.b.INSTANCE.c();
            } else {
                if (!v4.x2.e(compositingStrategy, companion.b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iB = y4.b.INSTANCE.b();
            }
            cVar2.Q(iB);
        }
        boolean z11 = true;
        if ((mutatedFields & 7963) != 0) {
            this.isMatrixDirty = true;
            this.isInverseMatrixDirty = true;
        }
        if (kotlin.jvm.internal.s.e(this.outline, scope.getOutline())) {
            z11 = false;
        } else {
            this.outline = scope.getOutline();
            u();
        }
        this.mutatedFields = scope.getMutatedFields();
        if (mutatedFields != 0 || z11) {
            s();
            if (this.ownerView.getIsArrEnabled()) {
                this.ownerView.x(getFrameRate());
            }
        }
    }

    @Override // n5.p1
    public boolean i(long position) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (position >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (position & 4294967295L));
        if (this.graphicsLayer.getClip()) {
            return w2.c(this.graphicsLayer.o(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // n5.p1
    public void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        p(true);
    }

    @Override // n5.p1
    public void j(float[] matrix) {
        float[] fArrN = n();
        if (fArrN != null) {
            v4.k3.o(matrix, fArrN);
        }
    }

    @Override // n5.p1
    public void k(long position) {
        if (this.ownerView.getIsArrEnabled()) {
            this.ownerView.x(o4.l.INSTANCE.a());
        }
        this.graphicsLayer.f0(position);
        s();
    }

    @Override // n5.p1
    public void l() {
        if (this.ownerView.getIsArrEnabled() && getFrameRate() != 0.0f) {
            this.ownerView.x(getFrameRate());
        }
        if (this.isDirty) {
            if (!m4.e(this.transformOrigin, m4.INSTANCE.a()) && !l6.s.e(this.graphicsLayer.getSize(), this.size)) {
                y4.c cVar = this.graphicsLayer;
                float f11 = m4.f(this.transformOrigin) * ((int) (this.size >> 32));
                cVar.S(u4.e.e((((long) Float.floatToRawIntBits(m4.g(this.transformOrigin) * ((int) (this.size & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32)));
            }
            this.graphicsLayer.F(this.density, this.layoutDirection, this.size, this.recordLambda);
            p(false);
        }
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public float getFrameRate() {
        return this.frameRate;
    }

    public void q(float f11) {
        this.frameRate = f11;
    }

    public void r(boolean z11) {
        this.isFrameRateFromParent = z11;
    }
}
