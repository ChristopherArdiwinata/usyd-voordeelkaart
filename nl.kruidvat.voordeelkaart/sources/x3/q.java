package x3;

import com.adyen.threeds2.R;
import kotlin.C3296f5;
import kotlin.C3804c0;
import kotlin.C3837g5;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import n2.a0;
import o4.m;
import t2.x;
import t2.x3;
import u5.ProgressBarRangeInfo;
import u5.g0;
import u5.i0;
import u5.w;
import v4.h4;
import v4.q3;
import v4.s3;
import v4.x0;
import w3.l1;
import x4.Stroke;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u001am\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00030\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u000f\u0010\u0016\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a;\u0010&\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010(\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u001fH\u0002¢\u0006\u0004\b(\u0010)\u001aC\u0010-\u001a\u00020\u0003*\u00020\u001e2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100\"\u001a\u00107\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u00106\"\u001a\u0010:\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00106\"\u0014\u0010<\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00100\"\u0014\u0010>\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00100¨\u0006@²\u0006\f\u0010?\u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, d2 = {"", "isRefreshing", "Lkotlin/Function0;", "Ll30/j0;", "onRefresh", "Lo4/m;", "modifier", "Lx3/s;", "state", "Lo4/e;", "contentAlignment", "Lkotlin/Function1;", "Lt2/x;", "indicator", "content", "n", "(ZLz30/a;Lo4/m;Lx3/s;Lo4/e;Lz30/q;Lz30/q;Lz3/q;II)V", "enabled", "Ll6/i;", "threshold", "v", "(Lo4/m;ZLx3/s;ZFLz30/a;)Lo4/m;", "x", "(Lz3/q;I)Lx3/s;", "Lw3/l1;", "progress", "Lv4/r1;", "color", "h", "(Lw3/l1;JLz3/q;I)V", "Lx4/f;", "", "alpha", "Lx3/a;", "values", "Lu4/g;", "arcBounds", "strokeWidth", "s", "(Lx4/f;JFLx3/a;Lu4/g;F)V", "g", "(F)Lx3/a;", "Lv4/q3;", "arrow", "bounds", "r", "(Lx4/f;Lv4/q3;Lu4/g;JFLx3/a;F)V", "a", "F", "StrokeWidth", "b", "ArcRadius", "c", "u", "()F", "SpinnerSize", "d", "t", "SpinnerContainerSize", "e", "ArrowWidth", "f", "ArrowHeight", "targetAlpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f85744a = l6.i.j((float) 2.5d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f85745b = l6.i.j((float) 5.5d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f85746c = l6.i.j(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f85747d = l6.i.j(40);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f85748e = l6.i.j(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f85749f = l6.i.j(5);

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.q<x, InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f85750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f85751b;

        a(s sVar, boolean z11) {
            this.f85750a = sVar;
            this.f85751b = z11;
        }

        public final void a(x xVar, InterfaceC3901q interfaceC3901q, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = (interfaceC3901q.X(xVar) ? 4 : 2) | i11;
            } else {
                i12 = i11;
            }
            if (!interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1028036671, i12, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:126)");
            }
            i.f85708a.g(this.f85750a, this.f85751b, xVar.j(o4.m.INSTANCE, o4.e.INSTANCE.m()), 0L, 0L, 0.0f, interfaceC3901q, 1572864, 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ j0 invoke(x xVar, InterfaceC3901q interfaceC3901q, Integer num) {
            a(xVar, interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    private static final x3.a g(float f11) {
        float fMax = (Math.max(Math.min(1.0f, f11) - 0.4f, 0.0f) * 5) / 3;
        float fM = f40.k.m(Math.abs(f11) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fM - (((float) Math.pow(fM, 2)) / 4))) * 0.5f;
        float f12 = 360;
        return new x3.a(fPow, fPow * f12, ((0.8f * fMax) + fPow) * f12, Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(final l1 l1Var, final long j11, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1353562852);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? interfaceC3901qJ.X(l1Var) : interfaceC3901qJ.G(l1Var) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1353562852, i12, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:631)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            Object obj = objE;
            if (objE == companion.a()) {
                q3 q3VarA = x0.a();
                q3VarA.j(s3.INSTANCE.a());
                interfaceC3901qJ.w(q3VarA);
                obj = q3VarA;
            }
            final q3 q3Var = (q3) obj;
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3837g5.e(new z30.a() { // from class: x3.m
                    @Override // z30.a
                    public final Object invoke() {
                        return Float.valueOf(q.l(l1Var));
                    }
                });
                interfaceC3901qJ.w(objE2);
            }
            final InterfaceC3928t5<Float> interfaceC3928t5E = i2.e.e(m((InterfaceC3928t5) objE2), C3296f5.b(y3.u.DefaultEffects, interfaceC3901qJ, 6), 0.0f, null, null, interfaceC3901qJ, 0, 28);
            m.Companion companion2 = o4.m.INSTANCE;
            int i13 = i12 & 14;
            boolean z11 = i13 == 4 || ((i12 & 8) != 0 && interfaceC3901qJ.G(l1Var));
            Object objE3 = interfaceC3901qJ.E();
            if (z11 || objE3 == companion.a()) {
                objE3 = new z30.l() { // from class: x3.n
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return q.i(l1Var, (i0) obj2);
                    }
                };
                interfaceC3901qJ.w(objE3);
            }
            o4.m mVarR = x3.r(w.a(companion2, (z30.l) objE3), f85746c);
            boolean zX = interfaceC3901qJ.X(interfaceC3928t5E) | (i13 == 4 || ((i12 & 8) != 0 && interfaceC3901qJ.G(l1Var))) | ((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32) | interfaceC3901qJ.G(q3Var);
            Object objE4 = interfaceC3901qJ.E();
            if (zX || objE4 == companion.a()) {
                z30.l lVar = new z30.l() { // from class: x3.o
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return q.j(l1Var, interfaceC3928t5E, j11, q3Var, (x4.f) obj2);
                    }
                };
                interfaceC3901qJ.w(lVar);
                objE4 = lVar;
            }
            a0.b(mVarR, (z30.l) objE4, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: x3.p
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.k(l1Var, j11, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(l1 l1Var, i0 i0Var) {
        if (l1Var.invoke() > 0.0f) {
            g0.o0(i0Var, new ProgressBarRangeInfo(l1Var.invoke(), f40.k.c(0.0f, 1.0f), 0));
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(l1 l1Var, InterfaceC3928t5 interfaceC3928t5, long j11, q3 q3Var, x4.f fVar) {
        x3.a aVarG = g(l1Var.invoke());
        float fFloatValue = ((Number) interfaceC3928t5.getValue()).floatValue();
        float rotation = aVarG.getRotation();
        long jC2 = fVar.c2();
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().h(rotation, jC2);
            float fO1 = fVar.O1(f85745b);
            float f11 = f85744a;
            u4.g gVarB = u4.h.b(u4.l.b(fVar.a()), fO1 + (fVar.O1(f11) / 2.0f));
            s(fVar, j11, fFloatValue, aVarG, gVarB, f11);
            r(fVar, q3Var, gVarB, j11, fFloatValue, aVarG, f11);
            drawContext.e().n();
            drawContext.g(jA);
            return j0.f45804a;
        } catch (Throwable th2) {
            drawContext.e().n();
            drawContext.g(jA);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(l1 l1Var, long j11, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        h(l1Var, j11, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(l1 l1Var) {
        return l1Var.invoke() >= 1.0f ? 1.0f : 0.3f;
    }

    private static final float m(InterfaceC3928t5<Float> interfaceC3928t5) {
        return interfaceC3928t5.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final boolean r16, final z30.a<l30.j0> r17, o4.m r18, x3.s r19, o4.e r20, z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r21, final z30.q<? super t2.x, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.q.n(boolean, z30.a, o4.m, x3.s, o4.e, z30.q, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(boolean z11, z30.a aVar, o4.m mVar, s sVar, o4.e eVar, z30.q qVar, z30.q qVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(z11, aVar, mVar, sVar, eVar, qVar, qVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    private static final void r(x4.f fVar, q3 q3Var, u4.g gVar, long j11, float f11, x3.a aVar, float f12) {
        q3Var.reset();
        q3Var.a(0.0f, 0.0f);
        float f13 = f85748e;
        q3Var.d((fVar.O1(f13) * aVar.getScale()) / 2, fVar.O1(f85749f) * aVar.getScale());
        q3Var.d(fVar.O1(f13) * aVar.getScale(), 0.0f);
        float fMin = ((Math.min(gVar.getRight() - gVar.getLeft(), gVar.getBottom() - gVar.getTop()) / 2.0f) + Float.intBitsToFloat((int) (gVar.g() >> 32))) - ((fVar.O1(f13) * aVar.getScale()) / 2.0f);
        q3Var.p(u4.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (gVar.g() & 4294967295L)) - fVar.O1(f12))) & 4294967295L) | (Float.floatToRawIntBits(fMin) << 32)));
        float endAngle = aVar.getEndAngle() - fVar.O1(f12);
        long jC2 = fVar.c2();
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().h(endAngle, jC2);
            x4.f.t2(fVar, q3Var, j11, f11, new Stroke(fVar.O1(f12), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        } finally {
            drawContext.e().n();
            drawContext.g(jA);
        }
    }

    private static final void s(x4.f fVar, long j11, float f11, x3.a aVar, u4.g gVar, float f12) {
        x4.f.H0(fVar, j11, aVar.getStartAngle(), aVar.getEndAngle() - aVar.getStartAngle(), false, gVar.l(), gVar.j(), f11, new Stroke(fVar.O1(f12), 0.0f, h4.INSTANCE.a(), 0, null, 26, null), null, 0, 768, null);
    }

    public static final float t() {
        return f85747d;
    }

    public static final float u() {
        return f85746c;
    }

    public static final o4.m v(o4.m mVar, boolean z11, s sVar, boolean z12, float f11, z30.a<j0> aVar) {
        return mVar.x(new j(z11, aVar, z12, sVar, f11, null));
    }

    public static /* synthetic */ o4.m w(o4.m mVar, boolean z11, s sVar, boolean z12, float f11, z30.a aVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        boolean z13 = z12;
        if ((i11 & 8) != 0) {
            f11 = i.f85708a.q();
        }
        return v(mVar, z11, sVar, z13, f11, aVar);
    }

    public static final s x(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(318623070, i11, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:585)");
        }
        Object[] objArr = new Object[0];
        k4.v<v, Float> vVarA = v.INSTANCE.a();
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new z30.a() { // from class: x3.l
                @Override // z30.a
                public final Object invoke() {
                    return q.y();
                }
            };
            interfaceC3901q.w(objE);
        }
        v vVar = (v) k4.d.e(objArr, vVarA, (z30.a) objE, interfaceC3901q, 384);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return vVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v y() {
        return new v();
    }
}
